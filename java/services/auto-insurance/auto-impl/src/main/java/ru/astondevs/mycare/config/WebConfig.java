package ru.astondevs.mycare.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import java.util.List;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void configureMessageConverters(List<HttpMessageConverter<?>> converters) {
        converters.stream()
            .filter(converter ->
                converter instanceof MappingJackson2HttpMessageConverter)
            .forEach(
                converter ->
                    ((MappingJackson2HttpMessageConverter) converter).setSupportedMediaTypes(
                        List.of(MediaType.APPLICATION_JSON, MediaType.APPLICATION_OCTET_STREAM)
                    ));
    }
}