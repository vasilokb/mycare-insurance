package ru.astondevs.mycare.config;

import java.net.InetAddress;
import javax.sql.DataSource;

import net.javacrumbs.shedlock.core.LockProvider;
import net.javacrumbs.shedlock.provider.jdbctemplate.JdbcTemplateLockProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class ShedLockConfig {

    @Value("${spring.application.name:unknown-app}")
    private String appName;

    @Value("${server.port:8087}")
    private String serverPort;

    /**
     * withTableName - имя таблицы для хранения блокировок.
     * withLockedByValue - указывает какое имя приложения будет записано в базу при блокировке
     * usingDbTime - вызывает в бд select now() для получения текущего времени
     */
    @Bean
    public LockProvider lockProvider(DataSource dataSource){
       String lockedByValue = generateLockedByValue();
       return new JdbcTemplateLockProvider(
           JdbcTemplateLockProvider.Configuration.builder()
               .withJdbcTemplate(new JdbcTemplate(dataSource))
               .withTableName("auto_service.shedlock")
               .withLockedByValue(lockedByValue)
               .usingDbTime()
               .build()
       );
    }

    private String generateLockedByValue() {
        try{
            return String.format("%s@%s:%s",
                appName,
                InetAddress.getLocalHost().getHostName(),
                serverPort);
        } catch (Exception e){
            return appName + "@unknown-host" + serverPort;
        }
    }
}
