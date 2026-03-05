package com.pia.orbitant.partymanagement.api.controller;

import com.github.fge.jsonpatch.JsonPatch;
import com.pia.orbitant.common.core.config.predicate.CommonPredicate;
import com.pia.orbitant.common.core.config.requestfilter.RequestFilter;
import com.pia.orbitant.common.core.config.responsefilter.ResponseFilter;
import com.pia.orbitant.common.core.exception.Error;
import com.pia.orbitant.common.core.exception.common.OrbitantException;
import com.pia.orbitant.common.postgresql.config.schemavalidation.JsonSchemaValidate;
import com.pia.orbitant.partymanagement.api.request.IndividualCreate;
import com.pia.orbitant.partymanagement.api.request.IndividualUpdate;
import com.pia.orbitant.partymanagement.entity.individual.Individual;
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
@Api(tags = "individual", description = "the individual API")
public interface IndividualApi {

    @RequestFilter
    @ApiOperation(
            value = "Creates a Individual",
            nickname = "createIndividual",
            notes = "This operation creates a Individual entity.",
            response = Individual.class,
            tags = {
                    "individual",
            })
    @ApiResponses(
            value = {
                    @ApiResponse(code = 201, message = "Created", response = Individual.class),
                    @ApiResponse(code = 400, message = "Bad Request", response = Error.class),
                    @ApiResponse(code = 401, message = "Unauthorized", response = Error.class),
                    @ApiResponse(code = 403, message = "Forbidden", response = Error.class),
                    @ApiResponse(code = 405, message = "Method Not allowed", response = Error.class),
                    @ApiResponse(code = 409, message = "Conflict", response = Error.class),
                    @ApiResponse(code = 500, message = "Internal Server Error", response = Error.class)
            })
    @RequestMapping(
            value = "/" + PartyConstants.INDIVIDUAL_END_POINT_RESOURCE,
            produces = {"application/json;charset=utf-8"},
            consumes = {"application/json;charset=utf-8"},
            method = RequestMethod.POST)
    ResponseEntity<Individual> createIndividual(
            @ApiParam(value = "The Individual to be created", required = true)
            @Valid
            @RequestBody
            @JsonSchemaValidate
                    IndividualCreate body)
            throws OrbitantException;

    @ApiOperation(
            value = "Deletes a Individual",
            nickname = "deleteIndividual",
            notes = "This operation deletes a Individual entity.",
            tags = {
                    "individual",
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
            value = "/" + PartyConstants.INDIVIDUAL_END_POINT_RESOURCE + "/{id}",
            produces = {"application/json;charset=utf-8"},
            method = RequestMethod.DELETE)
    ResponseEntity<Void> deleteIndividual(
            @ApiParam(value = "Identifier of the Individual", required = true) @PathVariable("id")
                    String id)
            throws OrbitantException;

    @ResponseFilter
    @ApiOperation(
            value = "List or find Individual objects",
            nickname = "listIndividual",
            notes = "This operation list or find Individual entities",
            response = Individual.class,
            responseContainer = "List",
            tags = {
                    "individual",
            })
    @ApiResponses(
            value = {
                    @ApiResponse(
                            code = 200,
                            message = "Success",
                            response = Individual.class,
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
            value = "/" + PartyConstants.INDIVIDUAL_END_POINT_RESOURCE,
            produces = {"application/json;charset=utf-8"},
            method = RequestMethod.GET)
    ResponseEntity<List<Individual>> listIndividual(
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
            @CommonPredicate(root = Individual.class) Predicate predicate)
            throws OrbitantException;

    @RequestFilter
    @ApiOperation(
            value = "Updates partially a Individual",
            nickname = "patchIndividual",
            notes = "This operation updates partially a Individual entity.",
            response = Individual.class,
            tags = {
                    "individual",
            })
    @ApiResponses(
            value = {
                    @ApiResponse(code = 200, message = "Updated", response = Individual.class),
                    @ApiResponse(code = 400, message = "Bad Request", response = Error.class),
                    @ApiResponse(code = 401, message = "Unauthorized", response = Error.class),
                    @ApiResponse(code = 403, message = "Forbidden", response = Error.class),
                    @ApiResponse(code = 404, message = "Not Found", response = Error.class),
                    @ApiResponse(code = 405, message = "Method Not allowed", response = Error.class),
                    @ApiResponse(code = 409, message = "Conflict", response = Error.class),
                    @ApiResponse(code = 500, message = "Internal Server Error", response = Error.class)
            })
    @RequestMapping(
            value = "/" + PartyConstants.INDIVIDUAL_END_POINT_RESOURCE + "/{id}",
            produces = {"application/json;charset=utf-8"},
            consumes = {"application/merge-patch+json;charset=utf-8"},
            method = RequestMethod.PATCH)
    ResponseEntity<Individual> patchIndividual(
            @ApiParam(value = "Identifier of the Individual", required = true) @PathVariable("id")
                    String id,
            @ApiParam(value = "The Individual to be updated", required = true)
            @Valid
            @JsonSchemaValidate
            @RequestBody
                    IndividualUpdate individual)
            throws OrbitantException;

    @ResponseFilter
    @ApiOperation(
            value = "Retrieves a Individual by ID",
            nickname = "retrieveIndividual",
            notes =
                    "This operation retrieves a Individual entity. Attribute selection is enabled for all first level attributes.",
            response = Individual.class,
            tags = {
                    "individual",
            })
    @ApiResponses(
            value = {
                    @ApiResponse(code = 200, message = "Success", response = Individual.class),
                    @ApiResponse(code = 400, message = "Bad Request", response = Error.class),
                    @ApiResponse(code = 401, message = "Unauthorized", response = Error.class),
                    @ApiResponse(code = 403, message = "Forbidden", response = Error.class),
                    @ApiResponse(code = 404, message = "Not Found", response = Error.class),
                    @ApiResponse(code = 405, message = "Method Not allowed", response = Error.class),
                    @ApiResponse(code = 409, message = "Conflict", response = Error.class),
                    @ApiResponse(code = 500, message = "Internal Server Error", response = Error.class)
            })
    @RequestMapping(
            value = "/" + PartyConstants.INDIVIDUAL_END_POINT_RESOURCE + "/{id}",
            produces = {"application/json;charset=utf-8"},
            method = RequestMethod.GET)
    ResponseEntity<Individual> retrieveIndividual(
            @ApiParam(value = "Identifier of the Individual", required = true) @PathVariable("id")
                    String id,
            @ApiParam(value = "Comma-separated properties to provide in response")
            @Valid
            @RequestParam(value = "fields", required = false)
                    String fields) throws OrbitantException;

    @RequestFilter
    @ApiOperation(
            value = "Updates partially a Individual",
            nickname = "patchIndividual",
            notes = "This operation updates partially a Individual entity.",
            response = Individual.class,
            tags = {
                    "individual",
            })
    @ApiResponses(
            value = {
                    @ApiResponse(code = 200, message = "Updated", response = Individual.class),
                    @ApiResponse(code = 400, message = "Bad Request", response = Error.class),
                    @ApiResponse(code = 401, message = "Unauthorized", response = Error.class),
                    @ApiResponse(code = 403, message = "Forbidden", response = Error.class),
                    @ApiResponse(code = 404, message = "Not Found", response = Error.class),
                    @ApiResponse(code = 405, message = "Method Not allowed", response = Error.class),
                    @ApiResponse(code = 409, message = "Conflict", response = Error.class),
                    @ApiResponse(code = 500, message = "Internal Server Error", response = Error.class)
            })
    @RequestMapping(
            value = "/" + PartyConstants.INDIVIDUAL_END_POINT_RESOURCE + "/{id}",
            produces = {"application/json;charset=utf-8"},
            consumes = {"application/json-patch+json;charset=utf-8"},
            method = RequestMethod.PATCH)
    ResponseEntity<Individual> patchIndividual(
            @ApiParam(value = "Identifier of the Individual", required = true) @PathVariable("id")
                    String id,
            @ApiParam(value = "The Individual to be updated", required = true)
            @RequestBody JsonPatch patch) throws OrbitantException;
}
