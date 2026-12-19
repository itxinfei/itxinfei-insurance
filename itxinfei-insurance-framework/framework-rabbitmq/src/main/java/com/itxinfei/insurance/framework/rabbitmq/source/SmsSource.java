package com.itxinfei.insurance.framework.rabbitmq.source;

import com.itxinfei.insurance.framework.rabbitmq.support.StreamBridgeChannel;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.MessageChannel;
import org.springframework.stereotype.Component;

/**
 * @ClassName SmsSource.java
 * @Description 短信消息队列的发送者（Spring Cloud Stream 4 函数式模型）
 */
@Component
public class SmsSource {

    public static final String SMS_OUTPUT = "sms-output";

    private final MessageChannel channel;

    public SmsSource(StreamBridge streamBridge) {
        this.channel = new StreamBridgeChannel(streamBridge, SMS_OUTPUT);
    }

    public MessageChannel smsOutput() {
        return channel;
    }
}
