package com.itxinfei.insurance.task.listen;

import com.alibaba.fastjson.JSONObject;
import com.itxinfei.insurance.file.feign.FileBusinessFeign;
import com.itxinfei.insurance.framework.commons.dto.file.FileVO;
import com.itxinfei.insurance.framework.rabbitmq.pojo.MqMessage;
import com.itxinfei.insurance.framework.rabbitmq.sink.FileSink;
import com.itxinfei.insurance.framework.rabbitmq.sink.WarrantySink;
import com.itxinfei.insurance.instance.feign.WarrantyFeign;
import com.rabbitmq.client.Channel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.context.annotation.Bean;
import org.springframework.messaging.Message;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.function.Consumer;

/**
 * @ClassName WarrantyListen.java
 * @Description 合同延迟处理监听
 */
@Component
@Slf4j
public class WarrantyListen {

    @Autowired
    WarrantyFeign warrantyFeign;

    @Bean
    public Consumer<Message<MqMessage>> warrantyInput() {
        return msg -> {
            MqMessage message = msg.getPayload();
            Channel channel = msg.getHeaders().get(AmqpHeaders.CHANNEL, Channel.class);
            Long deliveryTag = msg.getHeaders().get(AmqpHeaders.DELIVERY_TAG, Long.class);
            try {
            String jsonContent = message.getContent();
            log.info("========需要处理的合同订单：{}================", jsonContent);
            Boolean flag = warrantyFeign.cleanWarranty(jsonContent);
            log.info("========执行结果：{}================", flag);
            //执行成功签收
            if (flag){
                channel.basicAck(deliveryTag,false);
            }
            } catch (IOException e) {
                log.error("消息消费失败", e);
            }
        };
    }
}
