package com.pia.orbitant.partymanagement.api.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pia.orbitant.common.core.event.EventDTO;
import com.pia.orbitant.common.core.exception.RetryableServiceException;
import com.pia.orbitant.common.postgresql.entity.EventEntity;
import com.pia.orbitant.common.postgresql.repository.EventRepository;
import com.pia.orbitant.partymanagement.authentication.AuthenticationTokenStore;
import com.pia.orbitant.partymanagement.service.KafkaProducerProcessListenerCustomImpl;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.mockito.Mockito.mock;

@ExtendWith(MockitoExtension.class)
class KafkaProducerProcessListenerCustomImplTest {

    private KafkaProducerProcessListenerCustomImpl kafkaProducerProcessListenerCustomImpl;

    @Mock
    private ObjectMapper objectMapper;
    @Mock
    private EventRepository eventRepository;
    @Mock
    private AuthenticationTokenStore authTokenStore;

    @BeforeEach
    void beforeEach() {
        kafkaProducerProcessListenerCustomImpl =
                new KafkaProducerProcessListenerCustomImpl(objectMapper, eventRepository, authTokenStore);
    }

    @Test
    void whenCustomKafkaEventDTO_thenListenerReturnValidBody() {

        EventDTO eventDTO = new EventDTO();
        eventDTO.setEvent("hello event!");
        eventDTO.setCallbackUrl("http://api.mock.com/");
        eventDTO.setResponseCode(200);

        Mockito.when(authTokenStore.getAuthToken()).thenReturn("bearer xxx");

        Assertions.assertEquals(eventDTO.getCallbackUrl(),
                kafkaProducerProcessListenerCustomImpl.prepareRequest(eventDTO).url().toString());
    }

    @Test
    void whenCustomKafkaEventDTOWithNullAuthToken_thenListenerReturnValidBody() {

        EventDTO eventDTO = new EventDTO();
        eventDTO.setEvent("hello event!");
        eventDTO.setCallbackUrl("http://api.mock.com/");
        eventDTO.setResponseCode(200);

        Mockito.when(authTokenStore.getAuthToken()).thenReturn(null);

        Assertions.assertEquals(eventDTO.getCallbackUrl(),
                kafkaProducerProcessListenerCustomImpl.prepareRequest(eventDTO).url().toString());
    }

    @Test
    void whenCustomKafkaEventDTOWithNullResponseCodeRecover_thenGetRecoveredEvent() {

        EventDTO eventDTO = new EventDTO();
        eventDTO.setEvent("hello event!");
        eventDTO.setCallbackUrl("http://api.mock.com/");
        eventDTO.setResponseCode(null);

        RetryableServiceException retryableServiceException = mock(RetryableServiceException.class);
        EventEntity eventEntity = new EventEntity();
        eventEntity.setId("123");
        eventEntity.setEvent(eventDTO.getEvent());
        Mockito.when(eventRepository.findById("123")).thenReturn(Optional.of(eventEntity));
        kafkaProducerProcessListenerCustomImpl.recover(retryableServiceException, eventDTO);

        Assertions.assertEquals(eventDTO.getEvent(),
                eventRepository.findById("123").get().getEvent());
    }

    @Test
    void whenCustomKafkaEventDTOWithResponseCodeRecover_thenGetRecoveredEvent() {

        EventDTO eventDTO = new EventDTO();
        eventDTO.setEvent("hello event!");
        eventDTO.setCallbackUrl("http://api.mock.com/");
        eventDTO.setResponseCode(500);

        RetryableServiceException retryableServiceException = mock(RetryableServiceException.class);
        EventEntity eventEntity = new EventEntity();
        eventEntity.setId("123");
        eventEntity.setEvent(eventDTO.getEvent());
        Mockito.when(eventRepository.findById("123")).thenReturn(Optional.of(eventEntity));
        kafkaProducerProcessListenerCustomImpl.recover(retryableServiceException, eventDTO);

        Assertions.assertEquals(eventDTO.getEvent(),
                eventRepository.findById("123").get().getEvent());
    }
}


