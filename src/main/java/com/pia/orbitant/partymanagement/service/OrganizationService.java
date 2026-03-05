package com.pia.orbitant.partymanagement.service;

import com.github.fge.jsonpatch.JsonPatch;
import com.pia.orbitant.common.core.data.FindAllAttributesObject;
import com.pia.orbitant.common.core.exception.common.OrbitantException;
import com.pia.orbitant.partymanagement.api.request.OrganizationCreate;
import com.pia.orbitant.partymanagement.api.request.OrganizationUpdate;
import com.pia.orbitant.partymanagement.entity.organization.Organization;
import com.querydsl.core.types.Predicate;
import org.springframework.data.domain.Page;

public interface OrganizationService {
    Organization createOrganization(OrganizationCreate body) throws OrbitantException;

    void deleteOrganization(String id) throws OrbitantException;

    Page<Organization> listOrganization(Predicate predicate, FindAllAttributesObject validatedParams);

    Organization patchOrganization(String id, OrganizationUpdate organizationUpdate) throws OrbitantException;

    Organization retrieveOrganization(String id, String fields) throws OrbitantException;

    Organization jsonPatchOrganization(String id, JsonPatch patch) throws OrbitantException;

}
