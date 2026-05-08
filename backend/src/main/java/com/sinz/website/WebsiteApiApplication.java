package com.sinz.website;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.sinz.website.mapper")
@SpringBootApplication
public class WebsiteApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(WebsiteApiApplication.class, args);
    }
}
