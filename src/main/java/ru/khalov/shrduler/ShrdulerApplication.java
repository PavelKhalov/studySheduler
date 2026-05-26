package ru.khalov.shrduler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;


@EnableScheduling
@SpringBootApplication
public class ShrdulerApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShrdulerApplication.class, args);
    }

}
