package com.pia.orbitant.partymanagement.repository;

import com.pia.orbitant.partymanagement.entity.individual.Individual;
import org.springframework.data.querydsl.QuerydslPredicateExecutor;
import org.springframework.data.repository.CrudRepository;


public interface IndividualRepository
        extends CrudRepository<Individual, String>,
        QuerydslPredicateExecutor<Individual> {

}
