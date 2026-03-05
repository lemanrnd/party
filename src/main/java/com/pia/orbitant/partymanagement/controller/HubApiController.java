package com.pia.orbitant.partymanagement.controller;

import com.google.common.base.Strings;
import com.pia.orbitant.common.core.event.EventSubscriptionInput;
import com.pia.orbitant.common.core.exception.common.OrbitantException;
import com.pia.orbitant.common.core.service.HubService;
import com.pia.orbitant.common.postgresql.entity.EventSubscription;
import com.pia.orbitant.partymanagement.api.controller.HubApi;
import io.swagger.annotations.ApiParam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import javax.annotation.Generated;
import javax.servlet.http.HttpServletRequest;
import javax.validation.Valid;

@Slf4j
@Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Controller
public class HubApiController implements HubApi {

    private final HttpServletRequest request;

    private HubService<EventSubscription, EventSubscriptionInput> hubService;


    @Autowired
    public HubApiController(HubService hubService, HttpServletRequest request) {
        this.hubService = hubService;
        this.request = request;
    }

    public ResponseEntity<EventSubscription> registerListener(
            @ApiParam(
                    value = "Data containing the callback endpoint to deliver the information",
                    required = true)
            @Valid
            @RequestBody
                    EventSubscriptionInput body) throws OrbitantException {
        String accept = request.getHeader("Accept");
        if (!Strings.isNullOrEmpty(accept) && accept.contains("application/json")) {
            return new ResponseEntity<>(
                    hubService.registerListener(body), HttpStatus.CREATED);
        }

        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);
    }

    public ResponseEntity<Void> unregisterListener(
            @ApiParam(value = "The id of the registered listener", required = true) @PathVariable("id")
                    String listenerId) throws OrbitantException {
        hubService.unregisterListener(listenerId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
