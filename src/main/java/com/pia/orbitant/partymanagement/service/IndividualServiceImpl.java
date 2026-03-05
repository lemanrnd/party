package com.pia.orbitant.partymanagement.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.fge.jsonpatch.JsonPatch;
import com.github.fge.jsonpatch.JsonPatchException;
import com.google.common.base.Strings;
import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.common.core.component.JsonMergePatcher;
import com.pia.orbitant.common.core.config.ApplicationProperties;
import com.pia.orbitant.common.core.data.FindAllAttributesObject;
import com.pia.orbitant.common.core.exception.common.ExceptionFactory;
import com.pia.orbitant.common.core.exception.common.OrbitantException;
import com.pia.orbitant.common.core.service.EventService;
import com.pia.orbitant.common.core.util.CommonUtils;
import com.pia.orbitant.common.core.util.OffsetLimitPageable;
import com.pia.orbitant.common.core.util.TokenFieldExtractor;
import com.pia.orbitant.common.postgresql.entity.EventSubscription;
import com.pia.orbitant.common.postgresql.service.IfMatchService;
import com.pia.orbitant.common.postgresql.util.SortingUtil;
import com.pia.orbitant.partymanagement.api.request.IndividualCreate;
import com.pia.orbitant.partymanagement.api.request.IndividualUpdate;
import com.pia.orbitant.partymanagement.entity.individual.Individual;
import com.pia.orbitant.partymanagement.event.EventCreator;
import com.pia.orbitant.partymanagement.event.individual.*;
import com.pia.orbitant.partymanagement.event.individual.payload.*;
import com.pia.orbitant.partymanagement.repository.IndividualRepository;
import com.pia.orbitant.partymanagement.util.RequestDataValidation;
import com.querydsl.core.types.Predicate;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class IndividualServiceImpl implements IndividualService {

    private final EventService<EventSubscription, Object> eventService;
    private final IndividualRepository individualRepository;
    private final ObjectMapper objectMapper;
    private final JsonMergePatcher jsonMergePatcher;
    private final IfMatchService<Individual> ifMatchService;
    private final TokenFieldExtractor tokenFieldExtractor;
    private final ApplicationProperties applicationProperties;


    @Transactional
    @Override
    public Individual createIndividual(IndividualCreate body) throws OrbitantException {
        log.info("IndividualService -> createIndividual started! {}", body.getClass().getName());
        Individual individual = new Individual();
        CommonUtils.copyFromTo(body, individual);
        if (Strings.isNullOrEmpty(individual.getId())) {
            String generatedID = UUID.randomUUID().toString();
            individual.setId(generatedID);
        } else if (individualRepository.existsById(individual.getId())) {
            throw ExceptionFactory.Conflict.throwConflictException();
        }

        individual.setTenantId(getTokenTenantId());
        RequestDataValidation.checkValidIdentification(individual);
        individual = individualRepository.save(individual);

        individual.setHref(HrefUtil.getHref(Individual.class, individual.getId()));


        IndividualCreateEvent individualCreateEvent = EventCreator.createIndividualCreateEvent();
        individualCreateEvent.setEvent(new IndividualCreateEventPayload(individual));
        eventService.create(individualCreateEvent);

        log.info("IndividualService -> createIndividual completed!");
        return individual;
    }

    @Transactional
    @Override
    public void deleteIndividual(String id) throws OrbitantException {
        log.info("IndividualService -> deleteIndividual started!{}", id);
        Individual deletedIndividual = ifMatchService.ifMatchControl(id, individualRepository);
        checkTenancy(deletedIndividual.getTenantId());
        individualRepository.deleteById(id);

        IndividualDeleteEvent individualDeleteEvent = EventCreator.createIndividualDeleteEvent();
        individualDeleteEvent.setEvent(new IndividualDeleteEventPayload(deletedIndividual));
        eventService.create(individualDeleteEvent);

        log.info("IndividualService -> deleteIndividual completed!");
    }

    @Override
    public Page<Individual> listIndividual(Predicate predicate, FindAllAttributesObject validatedParams) {
        log.info("IndividualService -> listIndividual started! {} {} {}", validatedParams.getFields(), validatedParams.getOffset(), validatedParams.getLimit());

        Page<Individual> individuals = individualRepository.findAll(predicate, OffsetLimitPageable.of(
                validatedParams.getOffset(),
                validatedParams.getPage(),
                validatedParams.getLimit(),
                Sort.by(SortingUtil.createSortQuery(validatedParams.getSortProperty()))));

        individuals.stream()
                .forEach(
                        individual ->
                                individual.setHref(HrefUtil.getHref(Individual.class, individual.getId())));

        IndividualListEvent individualListEvent = EventCreator.createIndividualListEvent();
        individualListEvent.setEvent(new IndividualListEventPayload(individuals.getContent()));
        eventService.create(individualListEvent);
        log.info("IndividualService -> listIndividual completed!");
        return individuals;
    }

    @Transactional
    @Override
    public Individual patchIndividual(String id, IndividualUpdate individualUpdate)
            throws OrbitantException {

        log.info("IndividualService -> patchIndividual started! {}{}", individualUpdate.getClass().getName(), id);
        Individual individual = ifMatchService.ifMatchControl(id, individualRepository);
        checkTenancy(individual.getTenantId());
        String oldState = individual.getStatus();
        try {
            Individual patchedIndividual = jsonMergePatcher.mergePatch(objectMapper.writeValueAsString(individualUpdate), individual);
            handleUpdate(patchedIndividual, oldState);
        } catch (JsonProcessingException e) {
            throw ExceptionFactory.BadRequest.throwUnprocessablePayloadException();
        }


        log.info("IndividualService -> patchIndividual completed!");
        return individual;
    }

    @Override
    public Individual retrieveIndividual(String id, String fields) throws OrbitantException {
        log.info("IndividualService -> retrieveIndividual started! {}{}", id, fields);
        Individual individual =
                individualRepository
                        .findById(id)
                        .orElseThrow(ExceptionFactory.NotFound::throwNotFoundException);

        checkTenancy(individual.getTenantId());
        individual.setHref(HrefUtil.getHref(Individual.class, individual.getId()));

        IndividualRetrieveEvent individualRetrieveEvent = EventCreator.createIndividualRetrieveEvent();
        individualRetrieveEvent.setEvent(new IndividualRetrieveEventPayload(individual));
        eventService.create(individualRetrieveEvent);
        log.info("IndividualService -> retrieveIndividual completed!");
        return individual;
    }

    @Override
    @Transactional
    public Individual jsonPatchIndividual(String id, JsonPatch patch) throws OrbitantException {
        Individual individual = ifMatchService.ifMatchControl(id, individualRepository);
        checkTenancy(individual.getTenantId());
        String oldState = individual.getStatus();
        Individual patchedIndividual = applyPatchToIndividual(patch, individual);
        handleUpdate(patchedIndividual, oldState);

        log.info("IndividualService -> patchIndividual completed!");
        return individual;
    }

    private Individual applyPatchToIndividual(JsonPatch patch, Individual targetIndividual) throws OrbitantException {
        try {
            return applyPatch(targetIndividual, objectMapper.writeValueAsString(patch));
        } catch (IOException | JsonPatchException e) {
            throw ExceptionFactory.BadRequest.throwUnprocessablePayloadException();
        }
    }

    public <T> T applyPatch(T originalObj, String patchString) throws IOException, JsonPatchException {
        JsonNode patchNode = objectMapper.readTree(patchString);
        JsonPatch patch = JsonPatch.fromJson(patchNode);
        JsonNode originalObjNode = objectMapper.valueToTree(originalObj);
        TreeNode patchedObjNode = patch.apply(originalObjNode);
        return objectMapper.treeToValue(patchedObjNode, (Class<T>) originalObj.getClass());
    }

    private void handleUpdate(Individual newIndividual, String state) throws OrbitantException {
        RequestDataValidation.checkValidIdentification(newIndividual);
        newIndividual = individualRepository.save(newIndividual);
        newIndividual.setHref(HrefUtil.getHref(Individual.class, newIndividual.getId()));

        // attribute value change event
        IndividualAttributeValueChangeEvent individualAttributeValueChangeEvent =
                EventCreator.createIndividualAttributeValueChangeEvent();
        individualAttributeValueChangeEvent.setEvent(
                new IndividualAttributeValueChangeEventPayload(newIndividual));
        eventService.create(individualAttributeValueChangeEvent);

        // state change event
        if (!Objects.equals(state, newIndividual.getStatus())) {
            IndividualStateChangeEvent individualStateChangeEvent =
                    EventCreator.createIndividualStateChangeEvent();
            individualStateChangeEvent.setEvent(new IndividualStateChangeEventPayload(newIndividual));
            eventService.create(individualStateChangeEvent);
        }
    }

    private String getTokenTenantId() {
        return tokenFieldExtractor.extract(applicationProperties.getTenantIdField());
    }

    private void checkTenancy(String dbTenantId) throws OrbitantException {
        String tokenTenantId = getTokenTenantId();
        String adminTenantId = applicationProperties.getAdminTenantId();
        if (Strings.isNullOrEmpty(dbTenantId) ||
                Boolean.FALSE.equals(applicationProperties.getTenancyEnabled()) ||
                (!Strings.isNullOrEmpty(adminTenantId) && adminTenantId.equals(tokenTenantId))) {
            return;
        }
        if (!dbTenantId.equals(tokenTenantId)) {
            throw ExceptionFactory.Forbidden.throwForbiddenException();
        }
    }

    private void lemMAnDeneM(List<Order> orders) throws OrbitantException {
        for (Order o : orders) {
            if (o != null) {
                if (o.getStatus() != null) {
                    if (o.getStatus().equals("NEW")) {
                        if (o.getPrice() > 1000) {
                            System.out.println("High value new order: " + o.getId());
                            sendNotification(o);
                            saveToDatabase(o);
                        } else {
                            System.out.println("Normal new order: " + o.getId());
                            saveToDatabase(o);
                        }
                    } else if (o.getStatus().equals("CANCELLED")) {
                        System.out.println("Order cancelled: " + o.getId());
                        logCancelledOrder(o);
                    } else {
                        System.out.println("Unknown status");
                    }
                }
            }
        }
    }

    private void sendNotification(Order order) {
        System.out.println("Sending notification for order: " + order.getId());
    }

    private void saveToDatabase(Order order) {
        System.out.println("Saving order to database: " + order.getId());
    }

    private void logCancelledOrder(Order order) {
        System.out.println("Logging cancelled order: " + order.getId());
    }
}

class Order {

    private String id;
    private String status;
    private double price;

    public Order(String id, String status, double price) {
        this.id = id;
        this.status = status;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public double getPrice() {
        return price;
    }
}
