package com.fukuryo.kikan;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.fukuryo.kikan.dao")
public class KikanApplication {
    public static void main(String[] args) {
        SpringApplication.run(KikanApplication.class, args);
    }
}
