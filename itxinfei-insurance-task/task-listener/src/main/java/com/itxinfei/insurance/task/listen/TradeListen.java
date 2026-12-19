package com.itxinfei.insurance.task.listen;

import com.alibaba.fastjson.JSONObject;
import com.itxinfei.insurance.framework.commons.dto.log.LogBusinessVO;
import com.itxinfei.insurance.framework.commons.dto.trade.TradeVO;
import com.itxinfei.insurance.framework.rabbitmq.pojo.MqMessage;
import com.itxinfei.insurance.framework.rabbitmq.sink.TradeSink;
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
 * @ClassName SmsListen.java
 * @Description 交易业务监听
 */
@Slf4j
@Component
public class TradeListen {

    @Autowired
    WarrantyFeign warrantyFeign;

    @Bean
    public Consumer<Message<MqMessage>> tradeInput() {
        return msg -> {
            MqMessage message = msg.getPayload();
            Channel channel = msg.getHeaders().get(AmqpHeaders.CHANNEL, Channel.class);
            Long deliveryTag = msg.getHeaders().get(AmqpHeaders.DELIVERY_TAG, Long.class);
            try {
            String jsonContent = message.getContent();
            log.info("========需要同步结果的合同订单：{}================", jsonContent);
            TradeVO tradeVO = JSONObject.parseObject(jsonContent, TradeVO.class);
            Boolean flag = warrantyFeign.syncPayment(String.valueOf(tradeVO.getProductOrderNo()),tradeVO.getTradeState());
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
