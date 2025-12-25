package ru.astondevs.mycare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class PromoApplication {

    public static void main(String[] args) {
        SpringApplication.run(PromoApplication.class, args);
    }
}