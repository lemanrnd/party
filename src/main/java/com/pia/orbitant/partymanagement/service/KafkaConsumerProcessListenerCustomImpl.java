package com.pia.orbitant.partymanagement.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pia.orbitant.common.core.config.KafkaConsumerProcessListener;
import com.pia.orbitant.common.core.event.AbstractEvent;
import com.pia.orbitant.partymanagement.authentication.AuthenticationTokenStore;
import com.pia.orbitant.partymanagement.data.EventContextWrapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import static org.springframework.kafka.support.KafkaHeaders.RECEIVED;

@Component
@Primary
@RequiredArgsConstructor
@Slf4j
public class KafkaConsumerProcessListenerCustomImpl implements KafkaConsumerProcessListener {

    private final AuthenticationTokenStore authTokenStore;
    private final ObjectMapper objectMapper;

    @Override
    public Object init(ConsumerRecord<?, ?> consumerRecord) throws JsonProcessingException, ClassNotFoundException {
        Class<? extends AbstractEvent> eventClass = (Class<? extends AbstractEvent>) Class.forName((String) consumerRecord.key());
        log.info(eventClass.getSimpleName() + RECEIVED);
        String serializedEvent = (String) consumerRecord.value();
        JavaType type = objectMapper.getTypeFactory().constructParametricType(EventContextWrapper.class, eventClass);

        return objectMapper.readValue(serializedEvent, type);
    }

    @Override
    public AbstractEvent beforeProcess(Object obj) {
        EventContextWrapper<?> wrapped = (EventContextWrapper) obj;
        String authToken = wrapped.getAuthToken();
        authTokenStore.saveAuthToken(authToken);
        return (AbstractEvent) wrapped.getPayload();
    }

    @Override
    public Object afterProcess(Object obj) {
        return obj;
    }
}
