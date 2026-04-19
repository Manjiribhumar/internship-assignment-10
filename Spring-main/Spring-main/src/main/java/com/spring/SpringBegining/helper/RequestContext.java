package com.spring.SpringBegining.helper;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
public class RequestContext {

    public static Integer count = 0;

    RequestContext(){
        count++;
    }
}
