package ru.astondevs.mycare;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableDiscoveryClient
@EnableScheduling
public class TravelInsuranceApplication {
    public static void main(String[] args) {
        SpringApplication.run(TravelInsuranceApplication.class, args);
    }
}
