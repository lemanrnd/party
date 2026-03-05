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
import com.pia.orbitant.partymanagement.api.request.OrganizationCreate;
import com.pia.orbitant.partymanagement.api.request.OrganizationUpdate;
import com.pia.orbitant.partymanagement.entity.organization.Organization;
import com.pia.orbitant.partymanagement.event.EventCreator;
import com.pia.orbitant.partymanagement.event.organization.*;
import com.pia.orbitant.partymanagement.event.organization.payload.*;
import com.pia.orbitant.partymanagement.repository.OrganizationRepository;
import com.pia.orbitant.partymanagement.util.OrganizationCircularityUtil;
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
public class OrganizationServiceImpl implements OrganizationService {

    private static final String ORGANIZATION_NOT_FOUND = "Organization Not found : ";

    private final EventService<EventSubscription, Object> eventService;
    private final OrganizationRepository organizationRepository;
    private final ObjectMapper objectMapper;
    private final JsonMergePatcher jsonMergePatcher;
    private final OrganizationCircularityUtil circularityUtil;
    private final IfMatchService<Organization> ifMatchService;
    private final TokenFieldExtractor tokenFieldExtractor;
    private final ApplicationProperties applicationProperties;

    @Transactional
    @Override
    public Organization createOrganization(OrganizationCreate body)
            throws OrbitantException {
        log.info("OrganizationService -> createOrganization started! {}", body.getClass().getName());
        Organization organization = new Organization();

        CommonUtils.copyFromTo(body, organization);
        if (Strings.isNullOrEmpty(organization.getId())) {
            String generatedID = UUID.randomUUID().toString();
            organization.setId(generatedID);
        } else if (organizationRepository.existsById(organization.getId())) {
            throw ExceptionFactory.Conflict.throwConflictException();
        }

        organization.setTenantId(getTokenTenantId());
        organization.setType(Organization.class.getSimpleName());
        organization.setBaseType(Organization.class.getSimpleName());

        List<Organization> organizationList = circularityUtil.checkCircularityOnCreation(organization);
        organization = organizationRepository.saveAll(organizationList).iterator().next();
        organization.setHref(HrefUtil.getHref(Organization.class, organization.getId()));

        OrganizationCreateEvent organizationCreateEvent = EventCreator.createOrganizationCreateEvent();
        organizationCreateEvent.setEvent(new OrganizationCreateEventPayload(organization));
        eventService.create(organizationCreateEvent);

        log.info("OrganizationService -> createOrganization completed!");
        return organization;
    }

    @Transactional
    @Override
    public void deleteOrganization(String id) throws OrbitantException {
        log.info("OrganizationService -> deleteOrganization started!{}", id);
        Organization deletedOrganization = ifMatchService.ifMatchControl(id, organizationRepository);
        checkTenancy(deletedOrganization.getTenantId());
        Organization parentOrganization = circularityUtil.checkCircularityOnDelete(deletedOrganization);
        if (parentOrganization != null) {
            organizationRepository.save(parentOrganization);
        }
        organizationRepository.deleteById(id);

        OrganizationDeleteEvent organizationDeleteEvent = EventCreator.createOrganizationDeleteEvent();
        organizationDeleteEvent.setEvent(new OrganizationDeleteEventPayload(deletedOrganization));
        eventService.create(organizationDeleteEvent);

        log.info("OrganizationService -> deleteOrganization completed!");
    }

    @Override
    public Page<Organization> listOrganization(
            Predicate predicate, FindAllAttributesObject validatedParams) {
        log.info(
                "OrganizationService -> listOrganization started! {} {} {}",
                validatedParams.getFields(),
                validatedParams.getOffset(),
                validatedParams.getLimit());

        Page<Organization> organizations =
                organizationRepository.findAll(
                        predicate,
                        OffsetLimitPageable.of(
                                validatedParams.getOffset(),
                                validatedParams.getPage(),
                                validatedParams.getLimit(),
                                Sort.by(SortingUtil.createSortQuery(validatedParams.getSortProperty()))));

        organizations.stream()
                .forEach(
                        organization ->
                                organization.setHref(HrefUtil.getHref(Organization.class, organization.getId())));

        OrganizationListEvent organizationListEvent = EventCreator.createOrganizationListEvent();
        organizationListEvent.setEvent(new OrganizationListEventPayload(organizations.getContent()));
        eventService.create(organizationListEvent);
        log.info("OrganizationService -> listOrganization completed!");
        return organizations;
    }

    @Transactional
    @Override
    public Organization patchOrganization(String id, OrganizationUpdate organizationUpdate)
            throws OrbitantException {
        log.info(
                "OrganizationService -> patchOrganization started! {}{}",
                organizationUpdate.getClass().getName(),
                id);

        Organization organization = ifMatchService.ifMatchControl(id, organizationRepository);
        checkTenancy(organization.getTenantId());
        String oldState = organization.getStatus();
        try {
            Organization patchedOrganization = jsonMergePatcher.mergePatch(objectMapper.writeValueAsString(organizationUpdate), organization);
            handleUpdate(organization, patchedOrganization, oldState);
        } catch (JsonProcessingException e) {
            throw ExceptionFactory.BadRequest.throwUnprocessablePayloadException();
        }
        log.info("OrganizationService -> patchOrganization completed!");
        return organization;
    }

    @Override
    public Organization retrieveOrganization(String id, String fields) throws OrbitantException {
        log.info("OrganizationService -> retrieveOrganization started! {}{}", id, fields);
        Organization organization =
                organizationRepository
                        .findById(id)
                        .orElseThrow(ExceptionFactory.NotFound::throwNotFoundException);
        checkTenancy(organization.getTenantId());
        organization.setHref(HrefUtil.getHref(Organization.class, organization.getId()));

        OrganizationRetrieveEvent organizationRetrieveEvent = EventCreator.createOrganizationRetrieveEvent();
        organizationRetrieveEvent.setEvent(new OrganizationRetrieveEventPayload(organization));
        eventService.create(organizationRetrieveEvent);
        log.info("OrganizationService -> retrieveOrganization completed!");
        return organization;
    }

    @Transactional
    @Override
    public Organization jsonPatchOrganization(String id, JsonPatch patch)
            throws OrbitantException {
        Organization organization = ifMatchService.ifMatchControl(id, organizationRepository);
        checkTenancy(organization.getTenantId());
        String oldState = organization.getStatus();
        Organization patchedOrganization = applyPatchToOrganization(patch, organization);
        handleUpdate(organization, patchedOrganization, oldState);

        log.info("OrganizationService -> patchOrganization completed!");
        return organization;
    }

    private Organization applyPatchToOrganization(JsonPatch patch, Organization targetOrganization)
            throws OrbitantException {
        try {
            return applyPatch(targetOrganization, objectMapper.writeValueAsString(patch));
        } catch (IOException | JsonPatchException e) {
            throw ExceptionFactory.BadRequest.throwUnprocessablePayloadException();
        }
    }

    public <T> T applyPatch(T originalObj, String patchString)
            throws IOException, JsonPatchException {
        JsonNode patchNode = objectMapper.readTree(patchString);
        JsonPatch patch = JsonPatch.fromJson(patchNode);
        JsonNode originalObjNode = objectMapper.valueToTree(originalObj);
        TreeNode patchedObjNode = patch.apply(originalObjNode);
        return objectMapper.treeToValue(patchedObjNode, (Class<T>) originalObj.getClass());
    }

    private void handleUpdate(Organization organization, Organization patchedOrganization, String oldState) throws OrbitantException {
        List<Organization> organizationList =
                circularityUtil.checkCircularityOnUpdate(organization, patchedOrganization);
        organization = organizationRepository.saveAll(organizationList).iterator().next();
        organization.setHref(HrefUtil.getHref(Organization.class, organization.getId()));

        // attribute value change event
        OrganizationAttributeValueChangeEvent organizationAttributeValueChangeEvent =
                EventCreator.createOrganizationAttributeValueChangeEvent();
        organizationAttributeValueChangeEvent.setEvent(
                new OrganizationAttributeValueChangeEventPayload(organization));
        eventService.create(organizationAttributeValueChangeEvent);

        // state change event
        if (!Objects.equals(oldState, organization.getStatus())) {
            OrganizationStateChangeEvent organizationStateChangeEvent =
                    EventCreator.createOrganizationStateChangeEvent();
            organizationStateChangeEvent.setEvent(new OrganizationStateChangeEventPayload(organization));
            eventService.create(organizationStateChangeEvent);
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
}
