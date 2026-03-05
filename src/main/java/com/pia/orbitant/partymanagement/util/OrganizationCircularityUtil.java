package com.pia.orbitant.partymanagement.util;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.common.core.exception.common.ExceptionFactory;
import com.pia.orbitant.common.core.exception.common.OrbitantException;
import com.pia.orbitant.partymanagement.entity.organization.Organization;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationChildRelationship;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationParentRelationship;
import com.pia.orbitant.partymanagement.entity.organization.OrganizationRef;
import com.pia.orbitant.partymanagement.repository.OrganizationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Nullable;
import javax.validation.constraints.NotNull;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

@Component
public class OrganizationCircularityUtil {

    private static final String CHILD_NOT_FOUND = "Child Organization Not found : ";
    private static final String PARENT_ORGANIZATION_NOT_FOUND = "Parent Organization Not found : ";
    @Autowired
    OrganizationRepository organizationRepository;

    public List<Organization> checkCircularityOnUpdate(Organization currentOrganization, Organization updatedOrganization)
            throws OrbitantException {
        List<Organization> batchList = checkCircularityOnCreation(updatedOrganization);
        if (!CollectionUtils.isEmpty(currentOrganization.getOrganizationChildRelationship()) &&
                !CollectionUtils.isEmpty(updatedOrganization.getOrganizationChildRelationship())) {
            for (OrganizationChildRelationship organizationChild :
                    currentOrganization.getOrganizationChildRelationship()) {
                Organization childOrganization =
                        organizationRepository
                                .findById(organizationChild.getOrganization().getId()).orElseThrow(() ->
                                        ExceptionFactory.BadRequest.throwOtherBadRequestException(CHILD_NOT_FOUND +
                                                organizationChild.getOrganization().getId())
                                );
                if (childOrganization.getOrganizationParentRelationship() != null &&
                        childOrganization.getOrganizationParentRelationship().getOrganization().getId()
                                .equals(currentOrganization.getId())) {
                    childOrganization.setOrganizationParentRelationship(null);
                    batchList.add(1, childOrganization);
                }
            }
        }
        if (currentOrganization.getOrganizationParentRelationship() != null &&
                updatedOrganization.getOrganizationParentRelationship() != null) {
            OrganizationParentRelationship organizationParentRelationship =
                    currentOrganization.getOrganizationParentRelationship();
            Organization parentOrganization = organizationRepository
                    .findById(organizationParentRelationship.getOrganization().getId()).orElseThrow(() ->
                            ExceptionFactory.BadRequest.throwOtherBadRequestException(PARENT_ORGANIZATION_NOT_FOUND +
                                    organizationParentRelationship.getOrganization().getId())
                    );
            for (OrganizationChildRelationship childRelationship : parentOrganization.getOrganizationChildRelationship()) {
                if (childRelationship.getOrganization().getId().equals(currentOrganization.getId())) {
                    parentOrganization.getOrganizationChildRelationship().remove(childRelationship);
                    break;
                }
            }
            batchList.add(1, parentOrganization);
        }
        return batchList;
    }

    public List<Organization> checkCircularityOnCreation(Organization organization) throws OrbitantException {
        List<Organization> batchList = new LinkedList<>();
        batchList.add(0, organization);
        checkChildrenAndParentUniqueness(organization, null);

        organization.setHref(HrefUtil.getHref(Organization.class, organization.getId()));

        OrganizationRef organizationRef = new OrganizationRef();
        organizationRef.setId(organization.getId());
        organizationRef.setHref(organization.getHref());
        organizationRef.setName(organization.getTradingName());
        organizationRef.setType(organization.getType());
        organizationRef.setBaseType(organization.getBaseType());

        //add child(itself) to parent
        addChildToParent(organization, organizationRef, batchList);

        //add parent to children
        addParentToChildren(organization, organizationRef, batchList);

        return batchList;
    }

    public Organization checkCircularityOnDelete(Organization organization) throws OrbitantException {
        if (!CollectionUtils.isEmpty(organization.getOrganizationChildRelationship())) {
            throw ExceptionFactory.BadRequest.throwOtherBadRequestException("The given organization has child relationships!");
        }
        //remove child(current organization) from parent
        if (organization.getOrganizationParentRelationship() != null) {
            OrganizationParentRelationship organizationParentRelationship =
                    organization.getOrganizationParentRelationship();
            Organization parentOrganization = organizationRepository
                    .findById(organizationParentRelationship.getOrganization().getId()).orElseThrow(() ->
                            ExceptionFactory.BadRequest.throwOtherBadRequestException(PARENT_ORGANIZATION_NOT_FOUND +
                                    organizationParentRelationship.getOrganization().getId())
                    );
            for (OrganizationChildRelationship childRelationship : parentOrganization.getOrganizationChildRelationship()) {
                if (childRelationship.getOrganization().getId().equals(organization.getId())) {
                    parentOrganization.getOrganizationChildRelationship().remove(childRelationship);
                    break;
                }
            }
            return parentOrganization;
        }
        return null;
    }

    private void addChildToParent(Organization organization, OrganizationRef organizationRef, List<Organization> batchList)
            throws OrbitantException {
        OrganizationParentRelationship organizationParentRelationship =
                organization.getOrganizationParentRelationship();
        if (organizationParentRelationship != null) {
            Organization parentOrganization = organizationRepository
                    .findById(organizationParentRelationship.getOrganization().getId()).orElseThrow(() ->
                            ExceptionFactory.BadRequest.throwOtherBadRequestException(PARENT_ORGANIZATION_NOT_FOUND +
                                    organizationParentRelationship.getOrganization().getId())
                    );
            boolean contains = false;
            if (parentOrganization.getOrganizationChildRelationship() != null) {
                for (OrganizationChildRelationship organizationChildRelationship
                        : parentOrganization.getOrganizationChildRelationship()) {
                    if (organizationChildRelationship.getOrganization().getId().equals(organization.getId())) {
                        contains = true;
                        break;
                    }
                }
            }

            if (!contains) {
                OrganizationChildRelationship organizationChildRelationship = new OrganizationChildRelationship();
                organizationChildRelationship.setOrganization(organizationRef);
                organizationChildRelationship.setRelationshipType(organizationParentRelationship.getRelationshipType());
                parentOrganization.getOrganizationChildRelationship().add(organizationChildRelationship);
                batchList.add(parentOrganization);
            }
        }
    }

    private void addParentToChildren(Organization organization, OrganizationRef organizationRef, List<Organization> batchList) throws OrbitantException {
        if (!CollectionUtils.isEmpty(organization.getOrganizationChildRelationship())) {
            for (OrganizationChildRelationship organizationChild :
                    organization.getOrganizationChildRelationship()) {
                Organization childOrganization =
                        organizationRepository
                                .findById(organizationChild.getOrganization().getId()).orElseThrow(null);
                if (childOrganization.getOrganizationParentRelationship() != null &&
                        childOrganization.getOrganizationParentRelationship().getOrganization().getId()
                                .equals(organization.getId())) {
                    continue;
                }
                if (childOrganization.getOrganizationParentRelationship() != null) {
                    throw ExceptionFactory.BadRequest.throwOtherBadRequestException("The child relationship already has a parent! Parent organization id:" +
                            childOrganization.getOrganizationParentRelationship().getOrganization().getId());
                }
                OrganizationParentRelationship organizationParent = new OrganizationParentRelationship();
                organizationParent.setOrganization(organizationRef);
                organizationParent.setRelationshipType(organizationChild.getRelationshipType());

                childOrganization.setOrganizationParentRelationship(organizationParent);
                batchList.add(childOrganization);
            }
        }
    }

    //check whether organization.children and organization.parent are different
    private void checkChildrenAndParentUniqueness(@NotNull Organization organization, @Nullable Set<String> idList)
            throws OrbitantException {
        if (idList == null) {
            idList = new HashSet<>();
            idList.add(organization.getId());
            OrganizationParentRelationship organizationParentRelationship = organization.getOrganizationParentRelationship();
            if (organizationParentRelationship != null) {
                if (idList.contains(organizationParentRelationship.getOrganization().getId())) {
                    throw ExceptionFactory.BadRequest.throwOtherBadRequestException("Parent and children can not be same! Duplicate organization id: " +
                            organizationParentRelationship.getOrganization().getId());
                }
                idList.add(organizationParentRelationship.getOrganization().getId());
            }
        }
        if (CollectionUtils.isEmpty(organization.getOrganizationChildRelationship())) {
            return;
        }

        for (OrganizationChildRelationship organizationChildRelationship :
                organization.getOrganizationChildRelationship()) {
            Organization childOrganization = organizationRepository
                    .findById(organizationChildRelationship.getOrganization().getId()).orElseThrow(() ->
                            ExceptionFactory.BadRequest.throwOtherBadRequestException(CHILD_NOT_FOUND +
                                    organizationChildRelationship.getOrganization().getId())
                    );
            checkChildrenAndParentUniqueness(childOrganization, idList);
            if (idList.contains(organizationChildRelationship.getOrganization().getId())) {
                throw ExceptionFactory.BadRequest.throwOtherBadRequestException("Parent and children can not be same! Duplicate organization id: " +
                        organizationChildRelationship.getOrganization().getId());
            }
            idList.add(organizationChildRelationship.getOrganization().getId());
        }
    }

}
