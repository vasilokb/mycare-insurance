package ru.astondevs.mycare.config;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import ru.astondevs.mycare.starterexceptionhandler.service.MetricsService;
import ru.astondevs.mycare.starterexceptionhandler.service.impl.MicrometerMetricsServiceImpl;

@Configuration
public class RestConfig {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
