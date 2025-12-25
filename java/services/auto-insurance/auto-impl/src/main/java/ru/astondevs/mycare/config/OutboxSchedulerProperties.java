package ru.astondevs.mycare.config;

import java.time.Duration;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "outbox.scheduler")
public class OutboxSchedulerProperties {

    private Duration lockAtLeastFor;
    private Duration lockAtMostFor;

}
