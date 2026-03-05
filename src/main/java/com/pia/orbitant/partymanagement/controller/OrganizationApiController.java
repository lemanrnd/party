package com.pia.orbitant.partymanagement.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.fge.jsonpatch.JsonPatch;
import com.pia.orbitant.common.core.component.ValidationUtil;
import com.pia.orbitant.common.core.data.FindAllAttributesObject;
import com.pia.orbitant.common.core.exception.common.ExceptionFactory;
import com.pia.orbitant.common.core.exception.common.OrbitantException;
import com.pia.orbitant.partymanagement.api.controller.OrganizationApi;
import com.pia.orbitant.partymanagement.api.request.OrganizationCreate;
import com.pia.orbitant.partymanagement.api.request.OrganizationUpdate;
import com.pia.orbitant.partymanagement.entity.organization.Organization;
import com.pia.orbitant.partymanagement.service.OrganizationService;
import com.pia.orbitant.partymanagement.util.RequestDataValidation;
import com.pia.orbitant.partymanagement.util.ResponseUtil;
import com.querydsl.core.types.Predicate;
import io.swagger.annotations.ApiParam;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.List;

@Slf4j
@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")

@Controller
@RequiredArgsConstructor
public class OrganizationApiController implements OrganizationApi {

    @Autowired
    private OrganizationService organizationService;
    @Autowired
    private ObjectMapper objectMapper;
    @Autowired
    private ValidationUtil validationUtil;

    public ResponseEntity<Organization> createOrganization(
            @ApiParam(value = "The Organization to be created", required = true) @Valid @RequestBody
                    OrganizationCreate body) throws OrbitantException {
        try {
            String bodyJson = objectMapper.writeValueAsString(body);
            RequestDataValidation.checkValidation(bodyJson);
        } catch (JsonProcessingException e) {
            throw ExceptionFactory.BadRequest.throwUnprocessablePayloadException();
        }

        return new ResponseEntity<Organization>(
                organizationService.createOrganization(body), HttpStatus.CREATED);
    }

    public ResponseEntity<Void> deleteOrganization(
            @ApiParam(value = "Identifier of the Organization", required = true) @PathVariable("id")
                    String id) throws OrbitantException {

        organizationService.deleteOrganization(id);
        return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
    }

    public ResponseEntity<List<Organization>> listOrganization(
            @ApiParam(value = "Comma-separated properties to be provided in response")
            @Valid
            @RequestParam(value = "fields", required = false)
                    String fields,
            @ApiParam(value = "Requested index for start of resources to be provided in response")
            @Valid
            @RequestParam(value = "offset", required = false)
                    Integer offset,
            @ApiParam(value = "Requested number of resources to be provided in response")
            @Valid
            @RequestParam(value = "limit", required = false)
                    Integer limit,
            @ApiParam(value = "Comma-separated properties to sort fields in response")
            @Valid
            @RequestParam(value = "sort", required = false)
                    String sort,
            HttpServletResponse response,
            HttpServletRequest request,
            Predicate predicate) throws OrbitantException {

        FindAllAttributesObject attributes = validationUtil.checkFindAllAttributes(offset, limit, sort, fields);
        Page<Organization> pager = organizationService.listOrganization(predicate, attributes);
        HttpStatus status = ResponseUtil.getHttpStatus(pager, limit);
        HttpHeaders headers = ResponseUtil.preparePageHeaders(response, request, pager, offset);
        return new ResponseEntity<List<Organization>>(pager.getContent(), headers, status);
    }

    @Override
    public ResponseEntity<Organization> patchOrganization(String id, @Valid @RequestBody OrganizationUpdate organizationUpdate) throws OrbitantException {
        try {
            String bodyJson = objectMapper.writeValueAsString(organizationUpdate);
            RequestDataValidation.checkValidation(bodyJson);
        } catch (JsonProcessingException e) {
            throw ExceptionFactory.BadRequest.throwUnprocessablePayloadException();
        }
        RequestDataValidation.checkForNonPatchableAttributesInOrganizationUpdate(organizationUpdate);

        return new ResponseEntity<Organization>(organizationService.patchOrganization(id, organizationUpdate), HttpStatus.OK);
    }

    public ResponseEntity<Organization> retrieveOrganization(
            @ApiParam(value = "Identifier of the Organization", required = true) @PathVariable("id")
                    String id,
            @ApiParam(value = "Comma-separated properties to provide in response")
            @Valid
            @RequestParam(value = "fields", required = false)
                    String fields) throws OrbitantException {
        return new ResponseEntity<Organization>(organizationService.retrieveOrganization(id, fields), HttpStatus.OK);
    }

    @Override
    public ResponseEntity<Organization> patchOrganization(String id, JsonPatch patch) throws OrbitantException {
        return new ResponseEntity<Organization>(organizationService.jsonPatchOrganization(id, patch), HttpStatus.OK);
    }
}
