package com.itxinfei.insurance.framework.rabbitmq.source;

import com.itxinfei.insurance.framework.rabbitmq.support.StreamBridgeChannel;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.MessageChannel;
import org.springframework.stereotype.Component;

/**
 * @ClassName FileSource.java
 * @Description 文件消息队列的发送者（Spring Cloud Stream 4 函数式模型）
 */
@Component
public class FileSource {

    public static final String FILE_OUTPUT = "file-output";

    private final MessageChannel channel;

    public FileSource(StreamBridge streamBridge) {
        this.channel = new StreamBridgeChannel(streamBridge, FILE_OUTPUT);
    }

    public MessageChannel fileOutput() {
        return channel;
    }
}
