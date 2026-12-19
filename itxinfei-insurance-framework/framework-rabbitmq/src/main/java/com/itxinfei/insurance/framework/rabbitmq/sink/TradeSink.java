package com.itxinfei.insurance.framework.rabbitmq.sink;

/**
 * @ClassName TradeSink.java
 * @Description 交易接收端绑定名常量
 *
 * <p>Spring Cloud Stream 4 已移除 {@code @Input} 注解式绑定，接收端改为函数式 Consumer Bean。
 * 本类仅保留 binding 名常量，供 {@code spring.cloud.function.bindings} 映射使用。</p>
 */
public class TradeSink {

    public static final String TRADE_INPUT = "trade-input";

    private TradeSink() {
    }
}
