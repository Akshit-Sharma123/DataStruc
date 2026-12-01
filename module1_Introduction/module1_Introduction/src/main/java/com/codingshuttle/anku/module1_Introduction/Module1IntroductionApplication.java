package com.codingshuttle.anku.module1_Introduction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {
    @Autowired
    PaymentService paymentServiceObj1;
    @Autowired
    PaymentService paymentServiceObj2;
	public static void main(String[] args) {
        //System.out.println("anku");
        SpringApplication.run(Module1IntroductionApplication.class, args);
        //PaymentService paymentServiceObj=new PaymentService();


        //paymentServiceObj.pay();
        System.out.println("shi");
	}
    @Override
    public void run(String... args) {
        System.out.println(paymentServiceObj1.hashCode());
        System.out.println(paymentServiceObj2.hashCode());
        paymentServiceObj1.pay();
    }

}
