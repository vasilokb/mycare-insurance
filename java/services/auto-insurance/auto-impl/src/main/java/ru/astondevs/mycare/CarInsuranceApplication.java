package ru.astondevs.mycare;

import net.javacrumbs.shedlock.spring.annotation.EnableSchedulerLock;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableScheduling;
import ru.astondevs.mycare.config.OutboxSchedulerProperties;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
@EnableScheduling
@EnableConfigurationProperties(OutboxSchedulerProperties.class)
@EnableSchedulerLock(defaultLockAtMostFor = "PT30S")
public class CarInsuranceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CarInsuranceApplication.class, args);
    }
}
