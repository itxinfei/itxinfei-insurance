package com.itxinfei.insurance.framework.rabbitmq.support;

import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;

/**
 * 用 StreamBridge 实现的 MessageChannel 适配器。
 *
 * <p>Spring Cloud Stream 4 已移除 {@code @Output} 注解式绑定，发送端统一走 StreamBridge。
 * 该类让原有 {@code source.xxxOutput().send(message)} 的调用方式继续可用，业务代码无需改动。</p>
 */
public class StreamBridgeChannel implements MessageChannel {

    private final StreamBridge streamBridge;

    private final String bindingName;

    public StreamBridgeChannel(StreamBridge streamBridge, String bindingName) {
        this.streamBridge = streamBridge;
        this.bindingName = bindingName;
    }

    @Override
    public boolean send(Message<?> message) {
        return streamBridge.send(bindingName, message);
    }

    @Override
    public boolean send(Message<?> message, long timeout) {
        return streamBridge.send(bindingName, message);
    }
}
