package com.spring.SpringBegining.controller;

import com.spring.SpringBegining.helper.Configurations;
import com.spring.SpringBegining.model.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.ObjectInputFilter;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Slf4j
@RestController
@RefreshScope
@RequestMapping("health")
public class HealthCheck {
    static int i = 0;
    HealthCheck(){
        //Data.hasCodeOfBean.add(this.hashCode());
        i++;
    }
    @Autowired
    Configurations configurations;


    @GetMapping("/ok")
    public String ok(){


        log.error("Error message");
        log.info("Info Message message");
        return "ok";


    }

    @GetMapping("/getCount")
    public int getCount(){
        return i;
    }

    @GetMapping("/beans")
    Set<Integer> beans(){
        return Data.hasCodeOfBean;
    }

    @GetMapping("/getRequestId's")
    public List<Integer> getRequestIds(){
        return Data.requestIds;
    }


    @Value("${controller.message:This is default msg}")
    String message;
    @GetMapping("/property")
    public String getMessage(){

        return message;
    }

//    @Value("${custom.message:This is default message}")
//    String customMessage;
    @GetMapping("/custom")
    public String getMessagefromCustom(){

        return configurations.getCustomMessage();
    }
}
