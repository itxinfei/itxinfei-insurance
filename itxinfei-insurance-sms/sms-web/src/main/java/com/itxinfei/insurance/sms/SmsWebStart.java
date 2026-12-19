package com.itxinfei.insurance.sms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @Description：rabbit项目启动类
 */
@SpringBootApplication(scanBasePackages = "com.itxinfei.insurance")
public class SmsWebStart {

    public static void main(String[] args) {
        SpringApplication.run(SmsWebStart.class, args);
    }
}
