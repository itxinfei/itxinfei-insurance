package com.itxinfei.insurance.task.listen;

import com.alibaba.fastjson.JSONObject;
import com.itxinfei.insurance.file.feign.FileBusinessFeign;
import com.itxinfei.insurance.framework.commons.dto.file.FileVO;
import com.itxinfei.insurance.framework.rabbitmq.pojo.MqMessage;
import com.itxinfei.insurance.framework.rabbitmq.sink.FileSink;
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
 * @ClassName FileLosten.java
 * @Description TODO
 */
@Component
@Slf4j
public class FileListen {
    
    @Autowired
    FileBusinessFeign fileBusinessFeign;

    @Bean
    public Consumer<Message<MqMessage>> fileInput() {
        return msg -> {
            MqMessage message = msg.getPayload();
            Channel channel = msg.getHeaders().get(AmqpHeaders.CHANNEL, Channel.class);
            Long deliveryTag = msg.getHeaders().get(AmqpHeaders.DELIVERY_TAG, Long.class);
            try {
            String jsonConten = message.getContent();
            log.info("[onMessage][线程编号:{} 消息内容：{}]", Thread.currentThread().getId(), message);
            FileVO fileVO= JSONObject.parseObject(jsonConten,FileVO.class);
            Boolean flag = fileBusinessFeign.clearFileById(fileVO.getId());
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
