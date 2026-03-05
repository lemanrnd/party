package com.pia.orbitant.partymanagement.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pia.orbitant.common.postgresql.repository.HubRepository;
import com.pia.orbitant.partymanagement.AbstractTestBase;
import okhttp3.OkHttpClient;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.KafkaConsumer;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.kafka.annotation.EnableKafka;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public abstract class AbstractEventTest extends AbstractTestBase {

    @Autowired
    ObjectMapper objectMapper;

    @Autowired
    KafkaConsumer<String, String> kafkaConsumer;

    @Autowired
    private HubRepository hubRepository;

    @BeforeEach
    void setUp() {
        kafkaConsumer.subscribe(getEventsList());
    }

    @AfterEach
    void afterEach() {
        hubRepository.deleteAll();
    }

    @Autowired
    private ConcurrentHashMap<String, Set<String>> eventLogMap;


    List<String> callQuery(final String url, final String method) {
        final String key = url + method;
        if (eventLogMap.containsKey(key)) {
            return new ArrayList<>(eventLogMap.get(key));
        } else {
            return new ArrayList<>();
        }
    }

    @TestConfiguration
    static class EventConfig {
        @Bean
        @Primary
        public OkHttpClient okHttpClient() {
            return new OkHttpClient.Builder()
                    .eventListener(new SimpleLogEventsListener(eventLogMap()))
                    .build();
        }

        @Bean
        public OkHttpClient okHttpClientWithoutTracing() {
            return new OkHttpClient.Builder()
                    .eventListener(new SimpleLogEventsListener(eventLogMap()))
                    .build();
        }

        @Bean
        public ConcurrentHashMap<String, Set<String>> eventLogMap() {
            return new ConcurrentHashMap<>();
        }
    }
    @TestConfiguration
    @EnableKafka
    static class KafkaConsumerConfig {
        @Value(value = "${spring.kafka.consumer.bootstrap-servers}")
        private String bootstrapServers;

        @Bean(name = "kafkaTestConsumer")
        public KafkaConsumer<String, String> consumerFactory() {
            Map<String, Object> props = new HashMap<>();
            props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrapServers);
            props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
            props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
            props.put(ConsumerConfig.GROUP_ID_CONFIG, "temp-id");
            props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, "earliest");
            return new KafkaConsumer<>(props);
        }
    }

    abstract List<String> getEventsList();
}
