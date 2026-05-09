package com.dogwalking;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.dogwalking.mapper")
public class DogWalkingApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(DogWalkingApplication.class, args);
    }
}