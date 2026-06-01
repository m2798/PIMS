package com.mlt1;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.mlt1.mapper")
@SpringBootApplication
public class Myspringboot1Application {

    public static void main(String[] args) {

        SpringApplication.run(Myspringboot1Application.class, args);
    }

}
