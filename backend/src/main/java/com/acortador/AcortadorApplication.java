package com.acortador;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class AcortadorApplication {
    public static void main(String[] args) {
        SpringApplication.run(AcortadorApplication.class, args);
    }
}
