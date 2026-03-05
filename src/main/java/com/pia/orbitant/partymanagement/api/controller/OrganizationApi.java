package com.pia.orbitant.partymanagement.api.controller;

import com.github.fge.jsonpatch.JsonPatch;
import com.pia.orbitant.common.core.config.predicate.CommonPredicate;
import com.pia.orbitant.common.core.config.requestfilter.RequestFilter;
import com.pia.orbitant.common.core.config.responsefilter.ResponseFilter;
import com.pia.orbitant.common.core.exception.Error;
import com.pia.orbitant.common.core.exception.common.OrbitantException;
import com.pia.orbitant.common.postgresql.config.schemavalidation.JsonSchemaValidate;
import com.pia.orbitant.partymanagement.api.request.OrganizationCreate;
import com.pia.orbitant.partymanagement.api.request.OrganizationUpdate;
import com.pia.orbitant.partymanagement.entity.organization.Organization;
import com.pia.orbitant.partymanagement.util.PartyConstants;
import com.querydsl.core.types.Predicate;
import io.swagger.annotations.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.List;

@javax.annotation.Generated(
        value = "io.swagger.codegen.v3.generators.java.SpringCodegen",
        date = "2020-11-23T13:12:25.592184+03:00[Europe/Istanbul]")
@Api(tags = "organization", description = "the organization API")
public interface OrganizationApi {

    @RequestFilter
    @ApiOperation(
            value = "Creates a Organization",
            nickname = "createOrganization",
            notes = "This operation creates a Organization entity.",
            response = Organization.class,
            tags = {
                    "organization",
            })
    @ApiResponses(
            value = {
                    @ApiResponse(code = 201, message = "Created", response = Organization.class),
                    @ApiResponse(code = 400, message = "Bad Request", response = Error.class),
                    @ApiResponse(code = 401, message = "Unauthorized", response = Error.class),
                    @ApiResponse(code = 403, message = "Forbidden", response = Error.class),
                    @ApiResponse(code = 405, message = "Method Not allowed", response = Error.class),
                    @ApiResponse(code = 409, message = "Conflict", response = Error.class),
                    @ApiResponse(code = 500, message = "Internal Server Error", response = Error.class)
            })
    @RequestMapping(
            value = "/" + PartyConstants.ORGANIZATION_END_POINT_RESOURCE,
            produces = {"application/json;charset=utf-8"},
            consumes = {"application/json;charset=utf-8"},
            method = RequestMethod.POST)
    ResponseEntity<Organization> createOrganization(
            @ApiParam(value = "The Organization to be created", required = true)
            @Valid
            @RequestBody
            @JsonSchemaValidate
                    OrganizationCreate body) throws OrbitantException;

    ;

    @ApiOperation(
            value = "Deletes a Organization",
            nickname = "deleteOrganization",
            notes = "This operation deletes a Organization entity.",
            tags = {
                    "organization",
            })
    @ApiResponses(
            value = {
                    @ApiResponse(code = 204, message = "Deleted"),
                    @ApiResponse(code = 400, message = "Bad Request", response = Error.class),
                    @ApiResponse(code = 401, message = "Unauthorized", response = Error.class),
                    @ApiResponse(code = 403, message = "Forbidden", response = Error.class),
                    @ApiResponse(code = 404, message = "Not Found", response = Error.class),
                    @ApiResponse(code = 405, message = "Method Not allowed", response = Error.class),
                    @ApiResponse(code = 409, message = "Conflict", response = Error.class),
                    @ApiResponse(code = 500, message = "Internal Server Error", response = Error.class)
            })
    @RequestMapping(
            value = "/" + PartyConstants.ORGANIZATION_END_POINT_RESOURCE + "/{id}",
            produces = {"application/json;charset=utf-8"},
            method = RequestMethod.DELETE)
    ResponseEntity<Void> deleteOrganization(
            @ApiParam(value = "Identifier of the Organization", required = true) @PathVariable("id")
                    String id) throws OrbitantException;

    @ResponseFilter
    @ApiOperation(
            value = "List or find Organization objects",
            nickname = "listOrganization",
            notes = "This operation list or find Organization entities",
            response = Organization.class,
            responseContainer = "List",
            tags = {
                    "organization",
            })
    @ApiResponses(
            value = {
                    @ApiResponse(
                            code = 200,
                            message = "Success",
                            response = Organization.class,
                            responseContainer = "List"),
                    @ApiResponse(code = 400, message = "Bad Request", response = Error.class),
                    @ApiResponse(code = 401, message = "Unauthorized", response = Error.class),
                    @ApiResponse(code = 403, message = "Forbidden", response = Error.class),
                    @ApiResponse(code = 404, message = "Not Found", response = Error.class),
                    @ApiResponse(code = 405, message = "Method Not allowed", response = Error.class),
                    @ApiResponse(code = 409, message = "Conflict", response = Error.class),
                    @ApiResponse(code = 500, message = "Internal Server Error", response = Error.class)
            })
    @RequestMapping(
            value = "/" + PartyConstants.ORGANIZATION_END_POINT_RESOURCE,
            produces = {"application/json;charset=utf-8"},
            method = RequestMethod.GET)
    ResponseEntity<List<Organization>> listOrganization(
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
            @CommonPredicate(root = Organization.class) Predicate predicate) throws OrbitantException;

    @RequestFilter
    @ApiOperation(
            value = "Updates partially a Organization",
            nickname = "patchOrganization",
            notes = "This operation updates partially a Organization entity.",
            response = Organization.class,
            tags = {
                    "organization",
            })
    @ApiResponses(
            value = {
                    @ApiResponse(code = 200, message = "Updated", response = Organization.class),
                    @ApiResponse(code = 400, message = "Bad Request", response = Error.class),
                    @ApiResponse(code = 401, message = "Unauthorized", response = Error.class),
                    @ApiResponse(code = 403, message = "Forbidden", response = Error.class),
                    @ApiResponse(code = 404, message = "Not Found", response = Error.class),
                    @ApiResponse(code = 405, message = "Method Not allowed", response = Error.class),
                    @ApiResponse(code = 409, message = "Conflict", response = Error.class),
                    @ApiResponse(code = 500, message = "Internal Server Error", response = Error.class)
            })
    @RequestMapping(
            value = "/" + PartyConstants.ORGANIZATION_END_POINT_RESOURCE + "/{id}",
            produces = {"application/json;charset=utf-8"},
            consumes = {"application/merge-patch+json;charset=utf-8"},
            method = RequestMethod.PATCH)
    ResponseEntity<Organization> patchOrganization(
            @ApiParam(value = "Identifier of the Organization", required = true) @PathVariable("id")
                    String id,
            @ApiParam(value = "The Organization to be updated", required = true)
            @Valid @JsonSchemaValidate @RequestBody OrganizationUpdate organization) throws OrbitantException;

    @ResponseFilter
    @ApiOperation(
            value = "Retrieves a Organization by ID",
            nickname = "retrieveOrganization",
            notes =
                    "This operation retrieves a Organization entity. Attribute selection is enabled for all first level attributes.",
            response = Organization.class,
            tags = {
                    "organization",
            })
    @ApiResponses(
            value = {
                    @ApiResponse(code = 200, message = "Success", response = Organization.class),
                    @ApiResponse(code = 400, message = "Bad Request", response = Error.class),
                    @ApiResponse(code = 401, message = "Unauthorized", response = Error.class),
                    @ApiResponse(code = 403, message = "Forbidden", response = Error.class),
                    @ApiResponse(code = 404, message = "Not Found", response = Error.class),
                    @ApiResponse(code = 405, message = "Method Not allowed", response = Error.class),
                    @ApiResponse(code = 409, message = "Conflict", response = Error.class),
                    @ApiResponse(code = 500, message = "Internal Server Error", response = Error.class)
            })
    @RequestMapping(
            value = "/" + PartyConstants.ORGANIZATION_END_POINT_RESOURCE + "/{id}",
            produces = {"application/json;charset=utf-8"},
            method = RequestMethod.GET)
    ResponseEntity<Organization> retrieveOrganization(
            @ApiParam(value = "Identifier of the Organization", required = true) @PathVariable("id")
                    String id,
            @ApiParam(value = "Comma-separated properties to provide in response")
            @Valid
            @RequestParam(value = "fields", required = false)
                    String fields) throws OrbitantException;

    @RequestFilter
    @ApiOperation(
            value = "Updates partially a Organization",
            nickname = "patchOrganization",
            notes = "This operation updates partially a Organization entity.",
            response = Organization.class,
            tags = {
                    "organization",
            })
    @ApiResponses(
            value = {
                    @ApiResponse(code = 200, message = "Updated", response = Organization.class),
                    @ApiResponse(code = 400, message = "Bad Request", response = Error.class),
                    @ApiResponse(code = 401, message = "Unauthorized", response = Error.class),
                    @ApiResponse(code = 403, message = "Forbidden", response = Error.class),
                    @ApiResponse(code = 404, message = "Not Found", response = Error.class),
                    @ApiResponse(code = 405, message = "Method Not allowed", response = Error.class),
                    @ApiResponse(code = 409, message = "Conflict", response = Error.class),
                    @ApiResponse(code = 500, message = "Internal Server Error", response = Error.class)
            })
    @RequestMapping(
            value = "/" + PartyConstants.ORGANIZATION_END_POINT_RESOURCE + "/{id}",
            produces = {"application/json;charset=utf-8"},
            consumes = {"application/json-patch+json;charset=utf-8"},
            method = RequestMethod.PATCH)
    ResponseEntity<Organization> patchOrganization(
            @ApiParam(value = "Identifier of the Organization", required = true) @PathVariable("id")
                    String id,
            @ApiParam(value = "The Organization to be updated", required = true)
            @RequestBody JsonPatch patch) throws OrbitantException;

}
