package com.spring.SpringBegining.helper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@RefreshScope
@Configuration
public class Configurations {


    @Value("${controller.message}")
    String customMessage;

    public String getCustomMessage() {
        return customMessage;
    }
}
