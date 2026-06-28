package com.financeai.config;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.apache.kafka.clients.admin.NewTopic;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class KafkaConfigTest {

    @Autowired
    private KafkaTemplate<String, Object> kafkaTemplate;

    @Autowired(required = false)
    private NewTopic documentUploadTopic;

    @Test
    void shouldLoadKafkaTemplate() {
        assertNotNull(kafkaTemplate);
    }

    @Test
    void shouldLoadKafkaTopicBean() {
        assertNotNull(documentUploadTopic);
    }

}