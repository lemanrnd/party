package com.pia.orbitant.partymanagement.event;

import lombok.AllArgsConstructor;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.Request;
import okhttp3.Response;
import okio.Buffer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@AllArgsConstructor
public class SimpleLogEventsListener extends EventListener {

    private final Logger LOGGER = LoggerFactory.getLogger(SimpleLogEventsListener.class);

    private final ConcurrentHashMap<String, Set<String>> eventLogMap;

    @Override
    public void callStart(Call call) {
        String url = call.request().url().toString();
        String body;
        try {
            final Buffer buffer = new Buffer();
            call.request().body().writeTo(buffer);
            body = buffer.readUtf8();
        } catch (IOException e) {
            e.printStackTrace();
            body = e.getMessage();
        }
        String method = call.request().method();
        final String key = url + method;
        if (eventLogMap.containsKey(key)) {
            eventLogMap.get(key).add(body);
        } else {
            Set<String> list = new HashSet<>();
            list.add(body);
            eventLogMap.put(key, list);
        }
        LOGGER.info("url: {}, callStart at {}", url, LocalDateTime.now());

    }

    @Override
    public void requestHeadersEnd(Call call, Request request) {
        LOGGER.info("requestHeadersEnd at {} with headers {}", LocalDateTime.now(), request.headers());
    }

    @Override
    public void responseHeadersEnd(Call call, Response response) {
        LOGGER.info("responseHeadersEnd at {} with headers {}", LocalDateTime.now(), response.headers());
    }

    @Override
    public void callEnd(Call call) {
        LOGGER.info("callEnd at {}", LocalDateTime.now());
    }
}