package com.itxinfei.insurance.task.listen;

import com.alibaba.fastjson.JSONObject;
import com.itxinfei.insurance.framework.commons.dto.log.LogBusinessVO;
import com.itxinfei.insurance.framework.rabbitmq.pojo.MqMessage;
import com.itxinfei.insurance.framework.rabbitmq.sink.LogSink;
import com.itxinfei.insurance.points.feign.BusinessLogFeign;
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
 * @ClassName LogListen.java
 * @Description 日志监听
 */
@Slf4j
@Component
public class LogListen {

    @Autowired
    BusinessLogFeign businessLogFeign;

    @Bean
    public Consumer<Message<MqMessage>> logInput() {
        return msg -> {
            MqMessage message = msg.getPayload();
            Channel channel = msg.getHeaders().get(AmqpHeaders.CHANNEL, Channel.class);
            Long deliveryTag = msg.getHeaders().get(AmqpHeaders.DELIVERY_TAG, Long.class);
            try {
            String jsonContent = message.getContent();
            log.info("[onMessage][线程编号:{} 消息内容：{}]", Thread.currentThread().getId(), message);
            LogBusinessVO logBusinessVO = JSONObject.parseObject(jsonContent, LogBusinessVO.class);
            Boolean flag = businessLogFeign.createBusinessLog(logBusinessVO);
            if (flag) {
                //日志记录成功直接消费消息
                channel.basicAck(deliveryTag, false);
            }
            } catch (IOException e) {
                log.error("消息消费失败", e);
            }
        };
    }
}
