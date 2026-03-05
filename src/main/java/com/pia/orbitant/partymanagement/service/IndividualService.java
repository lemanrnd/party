package com.pia.orbitant.partymanagement.service;

import com.github.fge.jsonpatch.JsonPatch;
import com.pia.orbitant.common.core.data.FindAllAttributesObject;
import com.pia.orbitant.common.core.exception.common.OrbitantException;
import com.pia.orbitant.partymanagement.api.request.IndividualCreate;
import com.pia.orbitant.partymanagement.api.request.IndividualUpdate;
import com.pia.orbitant.partymanagement.entity.individual.Individual;
import com.querydsl.core.types.Predicate;
import org.springframework.data.domain.Page;


public interface IndividualService {

    Individual createIndividual(IndividualCreate body) throws OrbitantException;

    void deleteIndividual(String id) throws OrbitantException;

    Page<Individual> listIndividual(Predicate predicate, FindAllAttributesObject validatedParams);

    Individual patchIndividual(String id, IndividualUpdate individualUpdate) throws OrbitantException;

    Individual retrieveIndividual(String id, String fields) throws OrbitantException;

    Individual jsonPatchIndividual(String id, JsonPatch patch) throws OrbitantException;

}
