package ru.astondevs.mycare.kafka;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.astondevs.mycare.kafka.dto.ClaimStatusChangedEvent;
import ru.astondevs.mycare.kafka.properties.KafkaProperties;
import ru.astondevs.mycare.kafka.service.KafkaSender;
import ru.astondevs.mycare.model.enums.ClaimStatus;

@ExtendWith(MockitoExtension.class)
class KafkaServiceImplTest {

    @Mock
    KafkaSender sender;

    @Test
    void send_callsSenderWithCorrectTopic() {
        UUID uuid = UUID.randomUUID();

        KafkaProperties props = new KafkaProperties();
        Map<String, String> topics = new HashMap<>();
        topics.put("claim_status_changed", "claim_status_changed");
        KafkaProperties.Producer producer = new KafkaProperties.Producer();
        producer.setTopicNames(topics);
        props.setProducer(producer);

        KafkaServiceImpl service = new KafkaServiceImpl(sender, props);

        ClaimStatusChangedEvent dto = new ClaimStatusChangedEvent(uuid, ClaimStatus.APPROVED);

        // when
        service.send(dto);

        // then
        verify(sender).sendAsync("claim_status_changed", dto);
        verifyNoMoreInteractions(sender);
    }
}

