package com.pia.orbitant.partymanagement.data;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.pia.orbitant.partymanagement.AbstractTestBase;
import com.pia.orbitant.partymanagement.api.request.IndividualCreate;
import com.pia.orbitant.partymanagement.api.request.IndividualUpdate;
import com.pia.orbitant.partymanagement.databuilder.entity.AttachmentRefOrValueData;
import com.pia.orbitant.partymanagement.databuilder.entity.IndividualData;
import com.pia.orbitant.partymanagement.databuilder.entity.TaxDefinitionData;
import com.pia.orbitant.partymanagement.databuilder.entity.TaxExemptionCertificateData;
import com.pia.orbitant.partymanagement.databuilder.request.IndividualCreateData;
import com.pia.orbitant.partymanagement.databuilder.request.IndividualUpdateData;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.common.AttachmentRefOrValue;
import com.pia.orbitant.partymanagement.entity.common.TaxExemptionCertificate;
import com.pia.orbitant.partymanagement.entity.individual.Individual;
import com.pia.orbitant.partymanagement.repository.IndividualRepository;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.Optional;

import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;
import static org.springframework.test.web.servlet.ResultMatcher.matchAll;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;


class IndividualDataTest extends AbstractTestBase {

    @Autowired
    private IndividualRepository individualRepository;


    @Test
    void whenIndividualWithAttachmentRefOrValue_thenCreateIndividualMustSaveIndividualAndAttachmentRefOrValue() throws Exception {
        String id = TestDataUtil.generateRandomString();
        IndividualCreate create = IndividualCreateData.invalidBuilder().id(id).givenName("givenName").familyName("familyName").attachment(Arrays.asList(AttachmentRefOrValueData.builder().name("AttachmentRefOrValue Name").build())).build();
        mvc.perform(
                        post(TestDataUtil.POST_INDIVIDUAL_PATH)
                                .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                                .header("Content-Type", TestDataUtil.JSON_CONTENT_TYPE_HEADER)
                                .content(TestDataUtil.prepareRequestBody(create)))
                // then
                .andExpect(
                        matchAll(
                                status().is(HttpStatus.SC_CREATED),
                                jsonPath("$", notNullValue()),
                                header().exists("Content-Type"),
                                jsonPath("$.givenName", is("givenName")),
                                jsonPath("$.familyName", is("familyName")),
                                jsonPath("$.@type").isNotEmpty(),
                                jsonPath("$.@type", is(TestDataUtil.INDIVIDUAL_TYPE)),
                                jsonPath("$.@baseType").isNotEmpty(),
                                jsonPath("$.@baseType", is(TestDataUtil.INDIVIDUAL_BASE_TYPE)),
                                jsonPath("$.@schemaLocation").isNotEmpty(),
                                jsonPath("$.@schemaLocation", is(TestDataUtil.INDIVIDUAL_SCHEMA_LOCATION))));
        Optional<Individual> individual = individualRepository.findById(id);
        Assertions.assertTrue(individual.isPresent());
        Assertions.assertNotNull(individual.get().getAttachment());
    }

    @Test
    void givenIndividualWithoutAttachmentRefOrValue_whenAttachmentRefOrValue_thenPatchIndividualMustUpdateLastUpdateDateAndVersionNumber() throws Exception {
        String individualId = TestDataUtil.generateRandomString();
        Individual individual = individualRepository.save(IndividualData.builder().id(individualId).givenName("givenName").familyName("familyName").build());
        Assertions.assertNotNull(individual);
        Assertions.assertNotNull(individual.getId());
        Assertions.assertEquals(individualId, individual.getId());
        Assertions.assertNotNull(individual.getCreatedDate());
        Assertions.assertNotNull(individual.getUpdatedDate());
        OffsetDateTime savedIndividualUpdatedDate = individual.getUpdatedDate();
        Assertions.assertNotNull(individual.getRevision());
        Assertions.assertEquals(0L, individual.getRevision());
        AttachmentRefOrValue attachmentRefOrValue = AttachmentRefOrValueData.builder().name("AttachmentRefOrValue Name").build();
        IndividualUpdate individualUpdate = IndividualUpdateData.builder().attachment(Arrays.asList(attachmentRefOrValue)).build();
        mvc.perform(
                patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + individual.getId())
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                        .header("If-Match", individual.getRevision())
                        .content(TestDataUtil.prepareRequestBody(individualUpdate)));
        Optional<Individual> updatedIndividual = individualRepository.findById(individualId);
        Assertions.assertTrue(updatedIndividual.isPresent());
        Assertions.assertNotNull(updatedIndividual.get());
        Assertions.assertNotNull(updatedIndividual.get().getId());
        Assertions.assertEquals(individualId, updatedIndividual.get().getId());
        Assertions.assertNotEquals(savedIndividualUpdatedDate, updatedIndividual.get().getUpdatedDate());
        Assertions.assertEquals(1L, updatedIndividual.get().getRevision());

    }


    @Test
    void givenIndividualWithTaxExemptionCertificate_whenChangeTaxDefinition_thenPatchIndividualMustUpdateLastUpdateDateAndVersionNumber() throws Exception {
        String individualId = TestDataUtil.generateRandomString();
        TaxExemptionCertificate certificate = TaxExemptionCertificateData.builder().id(TestDataUtil.generateRandomString()).build();
        Individual individual = individualRepository.save(IndividualData.builder()
                .id(individualId)
                .givenName("givenName")
                .familyName("familyName")
                .taxExemptionCertificate(Arrays.asList(certificate))
                .build());
        Assertions.assertNotNull(individual);
        Assertions.assertNotNull(individual.getId());
        Assertions.assertEquals(individualId, individual.getId());
        Assertions.assertNotNull(individual.getCreatedDate());
        Assertions.assertNotNull(individual.getUpdatedDate());
        Assertions.assertNotNull(individual.getTaxExemptionCertificate());
        Assertions.assertEquals(1, individual.getTaxExemptionCertificate().size());
        OffsetDateTime savedIndividualUpdatedDate = individual.getUpdatedDate();
        Assertions.assertNotNull(individual.getRevision());
        Assertions.assertEquals(0L, individual.getRevision());
        certificate.setTaxDefinition(Arrays.asList(TaxDefinitionData.builder().id("789").taxType("taxType").build()));
        IndividualUpdate individualUpdate = IndividualUpdateData.builder().taxExemptionCertificate(Arrays.asList(certificate)).build();
        mvc.perform(
                patch(TestDataUtil.PATCH_INDIVIDUAL_PATH + individual.getId())
                        .header("Accept", TestDataUtil.JSON_ACCEPT_HEADER)
                        .header("Content-Type", TestDataUtil.MERGE_PATCH_CONTENT_TYPE_HEADER)
                        .header("If-Match", individual.getRevision())
                        .content(TestDataUtil.prepareRequestBody(individualUpdate)));
        Optional<Individual> updatedIndividual = individualRepository.findById(individualId);
        Assertions.assertTrue(updatedIndividual.isPresent());
        Assertions.assertNotNull(updatedIndividual.get());
        Assertions.assertNotNull(updatedIndividual.get().getId());
        Assertions.assertEquals(individualId, updatedIndividual.get().getId());
        Assertions.assertNotEquals(savedIndividualUpdatedDate, updatedIndividual.get().getUpdatedDate());
        Assertions.assertEquals(1L, updatedIndividual.get().getRevision());
    }


}
