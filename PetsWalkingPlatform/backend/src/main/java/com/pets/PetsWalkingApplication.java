package com.pets;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.pets.mapper")
public class PetsWalkingApplication {
    public static void main(String[] args) {
        SpringApplication.run(PetsWalkingApplication.class, args);
    }
}
