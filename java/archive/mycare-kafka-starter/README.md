### How to use it

1. Add starter to your pom file as
```xml
<dependency>
    <groupId>ru.astondevs.mycare</groupId>
    <artifactId>mycare-kafka-starter</artifactId>
    <version>0.0.1-SNAPSHOT</version>
</dependency>
```
2. In properties.yml set prams as:
```yaml
mycare:
    kafka:
        producer:
           {bootstrapServers, topic, transactionalId}
```

3. Use methods from KafkaProducerServiceApiImpl:
```java    
    sendIdempotentMessage(String topic, M message);
```