package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.individual.LanguageAbility;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class LanguageAbilityData {

    public static final String DEFAULT_LANGUAGE_CODE = "Code";
    public static final String DEFAULT_LANGUAGE_NAME = "Name";

    public static final String BASE_TYPE = "LanguageAbility";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(LanguageAbility.class);
    public static final String TYPE = "LanguageAbility";

    private LanguageAbilityData() {
    }

    @Builder(builderMethodName = "builder")
    public static LanguageAbility build(
            Boolean isFavouriteLanguage,
            String languageCode,
            String languageName,
            String listeningProficiency,
            String readingProficiency,
            String speakingProficiency,
            String writingProficiency,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        LanguageAbility languageAbility = new LanguageAbility();
        languageAbility.setIsFavouriteLanguage(isFavouriteLanguage);
        languageAbility.setLanguageCode(StringUtils.isEmpty(languageCode) ? DEFAULT_LANGUAGE_CODE : languageCode);
        languageAbility.setLanguageName(StringUtils.isEmpty(languageName) ? DEFAULT_LANGUAGE_NAME : languageName);
        languageAbility.setListeningProficiency(listeningProficiency);
        languageAbility.setReadingProficiency(readingProficiency);
        languageAbility.setSpeakingProficiency(speakingProficiency);
        languageAbility.setWritingProficiency(writingProficiency);
        languageAbility.setValidFor(validFor);
        languageAbility.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        languageAbility.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        languageAbility.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return languageAbility;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<LanguageAbility> buildAsListFilledWithRandomData(
            Boolean isFavouriteLanguage,
            String languageCode,
            String languageName,
            String listeningProficiency,
            String readingProficiency,
            String speakingProficiency,
            String writingProficiency,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        LanguageAbility languageAbility = new LanguageAbility();
        languageAbility.setIsFavouriteLanguage(isFavouriteLanguage);
        languageAbility.setLanguageCode(StringUtils.isEmpty(languageCode) ? DEFAULT_LANGUAGE_CODE : languageCode);
        languageAbility.setLanguageName(StringUtils.isEmpty(languageName) ? DEFAULT_LANGUAGE_NAME : languageName);
        languageAbility.setListeningProficiency(listeningProficiency);
        languageAbility.setReadingProficiency(readingProficiency);
        languageAbility.setSpeakingProficiency(speakingProficiency);
        languageAbility.setWritingProficiency(writingProficiency);
        languageAbility.setValidFor(validFor);
        languageAbility.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        languageAbility.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        languageAbility.setType(StringUtils.isEmpty(type) ? TYPE : type);

        TestDataUtil.fillObjectPrimitivesWithDummyData(languageAbility, languageAbility.getClass());

        return Arrays.asList(languageAbility);
    }

}
