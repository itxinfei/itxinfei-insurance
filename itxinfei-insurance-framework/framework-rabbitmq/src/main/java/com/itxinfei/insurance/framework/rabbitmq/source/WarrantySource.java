package com.itxinfei.insurance.framework.rabbitmq.source;

import com.itxinfei.insurance.framework.rabbitmq.support.StreamBridgeChannel;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.MessageChannel;
import org.springframework.stereotype.Component;

/**
 * @ClassName WarrantySource.java
 * @Description 合同消息队列的发送者（Spring Cloud Stream 4 函数式模型）
 */
@Component
public class WarrantySource {

    public static final String WARRANTY_OUTPUT = "warranty-output";

    private final MessageChannel channel;

    public WarrantySource(StreamBridge streamBridge) {
        this.channel = new StreamBridgeChannel(streamBridge, WARRANTY_OUTPUT);
    }

    public MessageChannel warrantyOutput() {
        return channel;
    }
}
