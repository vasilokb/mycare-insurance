package ru.astondevs.implservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ImplServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ImplServiceApplication.class, args);
	}
}
