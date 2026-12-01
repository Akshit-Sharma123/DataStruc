package com.codingshuttle.anku.module1_Introduction;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

//@Component
@Service
public class PaymentService {
    public void pay(){
        System.out.println("Paying");
    }
    @PostConstruct
    public void fx1(){
        System.out.println("Before paying");
    }
    @PreDestroy
    public void fx2(){
        System.out.println("After payment is done");
    }
}
