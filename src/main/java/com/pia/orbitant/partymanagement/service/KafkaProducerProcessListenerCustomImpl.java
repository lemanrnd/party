package com.pia.orbitant.partymanagement.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.pia.orbitant.common.core.config.KafkaProducerProcessListener;
import com.pia.orbitant.common.core.event.EventDTO;
import com.pia.orbitant.common.core.exception.RetryableServiceException;
import com.pia.orbitant.common.postgresql.entity.EventEntity;
import com.pia.orbitant.common.postgresql.repository.EventRepository;
import com.pia.orbitant.partymanagement.authentication.AuthenticationTokenStore;
import com.pia.orbitant.partymanagement.data.EventContextWrapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
@RequiredArgsConstructor
@Slf4j
public class KafkaProducerProcessListenerCustomImpl implements KafkaProducerProcessListener<String, Object> {

    private final ObjectMapper objectMapper;
    private final EventRepository eventRepository;
    private final AuthenticationTokenStore authTokenStore;

    @Override
    public String beforeProduce(Object o) throws JsonProcessingException {
        return objectMapper.writeValueAsString(new EventContextWrapper<>(authTokenStore.getAuthToken(), o));
    }

    @Override
    public Request prepareRequest(EventDTO eventDTO) {
        RequestBody reqBody = RequestBody.create(MediaType.parse("application/json"), eventDTO.getEvent());
        Request.Builder builder = new Request.Builder().url(eventDTO.getCallbackUrl());
        String authToken = authTokenStore.getAuthToken();
        if (authToken != null) {
            builder.addHeader("Authorization", authToken);
        }
        return builder.post(reqBody).build();
    }

    @Override
    public void recover(RetryableServiceException e, EventDTO eventDTO) {
        log.error("Event publishing to hub subscribers created exception. Recover is triggered. Exception: {}", e.getMessage());
        EventEntity eventEntity = new EventEntity();
        eventEntity.setEvent(eventDTO.getEvent());
        eventEntity.setResponseCode(eventDTO.getResponseCode() == null ? 500 : eventDTO.getResponseCode());
        eventRepository.save(eventEntity);
    }
}
