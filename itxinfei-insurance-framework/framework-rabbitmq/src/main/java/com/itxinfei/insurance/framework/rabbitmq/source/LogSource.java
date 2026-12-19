package com.itxinfei.insurance.framework.rabbitmq.source;

import com.itxinfei.insurance.framework.rabbitmq.support.StreamBridgeChannel;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.MessageChannel;
import org.springframework.stereotype.Component;

/**
 * @ClassName LogSource.java
 * @Description 日志消息队列的发送者（Spring Cloud Stream 4 函数式模型）
 */
@Component
public class LogSource {

    public static final String LOG_OUTPUT = "log-output";

    private final MessageChannel channel;

    public LogSource(StreamBridge streamBridge) {
        this.channel = new StreamBridgeChannel(streamBridge, LOG_OUTPUT);
    }

    public MessageChannel logOutput() {
        return channel;
    }
}
