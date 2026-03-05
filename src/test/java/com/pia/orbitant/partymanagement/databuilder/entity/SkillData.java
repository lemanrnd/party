package com.pia.orbitant.partymanagement.databuilder.entity;

import com.pia.orbitant.common.core.component.HrefUtil;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.databuilder.util.TestDataUtil;
import com.pia.orbitant.partymanagement.entity.individual.Skill;
import lombok.Builder;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.List;

public class SkillData {

    public static final String DEFAULT_SKILL_CODE = "Code";
    public static final String DEFAULT_SKILL_NAME = "Name";


    public static final String BASE_TYPE = "Skill";
    public static final String SCHEMA_LOCATION = "https://host:port/" + HrefUtil.getSchemaLocation(Skill.class);
    public static final String TYPE = "Skill";

    private SkillData() {
    }

    @Builder(builderMethodName = "builder")
    public static Skill build(
            String comment,
            String evaluatedLevel,
            String skillCode,
            String skillName,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        Skill skill = new Skill();
        skill.setComment(comment);
        skill.setEvaluatedLevel(evaluatedLevel);
        skill.setSkillCode(StringUtils.isEmpty(skillCode) ? DEFAULT_SKILL_CODE : skillCode);
        skill.setSkillName(StringUtils.isEmpty(skillName) ? DEFAULT_SKILL_NAME : skillName);
        skill.setValidFor(validFor);
        skill.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        skill.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        skill.setType(StringUtils.isEmpty(type) ? TYPE : type);
        return skill;
    }

    @Builder(builderMethodName = "builderAsListFilledWithRandomData")
    public static List<Skill> buildAsListFilledWithRandomData(
            String comment,
            String evaluatedLevel,
            String skillCode,
            String skillName,
            TimePeriod validFor,
            String baseType,
            String schemaLocation,
            String type) {

        Skill skill = new Skill();
        skill.setComment(comment);
        skill.setEvaluatedLevel(evaluatedLevel);
        skill.setSkillCode(StringUtils.isEmpty(skillCode) ? DEFAULT_SKILL_CODE : skillCode);
        skill.setSkillName(StringUtils.isEmpty(skillName) ? DEFAULT_SKILL_NAME : skillName);
        skill.setValidFor(validFor);
        skill.setBaseType(StringUtils.isEmpty(baseType) ? BASE_TYPE : baseType);
        skill.setSchemaLocation(
                StringUtils.isEmpty(schemaLocation) ? SCHEMA_LOCATION : schemaLocation);
        skill.setType(StringUtils.isEmpty(type) ? TYPE : type);

        TestDataUtil.fillObjectPrimitivesWithDummyData(skill, skill.getClass());

        return Arrays.asList(skill);
    }
}
