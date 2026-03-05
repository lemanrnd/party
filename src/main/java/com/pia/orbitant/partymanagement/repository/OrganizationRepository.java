package com.pia.orbitant.partymanagement.repository;

import com.pia.orbitant.partymanagement.entity.organization.Organization;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.CrudRepository;


public interface OrganizationRepository
        extends CrudRepository<Organization, String>,
        QuerydslPredicateExecutor<Organization> {
}
