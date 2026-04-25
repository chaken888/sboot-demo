package com.chaken;

import org.dromara.easyes.spring.annotation.EsMapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EsMapperScan("com.chaken.es.mapper")
public class SbootDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(SbootDemoApplication.class, args);
    }

}
