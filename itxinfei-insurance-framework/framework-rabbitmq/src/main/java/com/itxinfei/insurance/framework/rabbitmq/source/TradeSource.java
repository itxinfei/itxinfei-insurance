package com.itxinfei.insurance.framework.rabbitmq.source;

import com.itxinfei.insurance.framework.rabbitmq.support.StreamBridgeChannel;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.messaging.MessageChannel;
import org.springframework.stereotype.Component;

/**
 * @ClassName TradeSource.java
 * @Description 交易消息队列的发送者（Spring Cloud Stream 4 函数式模型）
 */
@Component
public class TradeSource {

    public static final String TRADE_OUTPUT = "trade-output";

    private final MessageChannel channel;

    public TradeSource(StreamBridge streamBridge) {
        this.channel = new StreamBridgeChannel(streamBridge, TRADE_OUTPUT);
    }

    public MessageChannel tradeOutput() {
        return channel;
    }
}
