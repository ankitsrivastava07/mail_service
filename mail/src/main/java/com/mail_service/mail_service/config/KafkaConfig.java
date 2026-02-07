package com.mail_service.mail_service.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {
    @Value("${kafka.topic.name}")
    private String topicName;

    @Bean
    public NewTopic mailTopic() {
        // name, numPartitions, replicationFactor
        return TopicBuilder.name(topicName)
                .partitions(3)       // Allows 3 consumers to work in parallel
                .replicas(1)// Set to 3 in a real production cluster
                .build();
    }

}
