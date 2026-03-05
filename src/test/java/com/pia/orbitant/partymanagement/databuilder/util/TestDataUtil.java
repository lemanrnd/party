package com.pia.orbitant.partymanagement.databuilder.util;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.pia.orbitant.common.core.config.ObjectMapperConfiguration;
import com.pia.orbitant.partymanagement.data.Quantity;
import com.pia.orbitant.partymanagement.data.TimePeriod;
import com.pia.orbitant.partymanagement.util.PartyConstants;
import org.apache.commons.lang3.RandomStringUtils;

import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Random;

public interface TestDataUtil {

    String INDIVIDUAL_API = "/" + PartyConstants.INDIVIDUAL_END_POINT_RESOURCE;
    String ORGANIZATION_API = "/" + PartyConstants.ORGANIZATION_END_POINT_RESOURCE;

    String POST_INDIVIDUAL_PATH = "/individual";
    String GET_INDIVIDUAL_PATH = "/individual";
    String PATCH_INDIVIDUAL_PATH = "/individual/";
    String INDIVIDUAL_TYPE = "Individual";
    String INDIVIDUAL_BASE_TYPE = "Individual";
    String INDIVIDUAL_SCHEMA_LOCATION = "https://host:port/api/partyManagement/v4/schema/individual.json";


    String POST_ORGANIZATION_PATH = "/organization";
    String GET_ORGANIZATION_PATH = "/organization";
    String PATCH_ORGANIZATION_PATH = "/organization/";
    String DELETE_ORGANIZATION_PATH = "/organization/";
    String ORGANIZATION_TYPE = "Organization";
    String ORGANIZATION_BASE_TYPE = "Organization";
    String ORGANIZATION_SCHEMA_LOCATION = "https://host:port/api/partyManagement/v4/schema/organization.json";

    String POST_LISTENER_PATH = "/hub";
    String DELETE_LISTENER_PATH = "/hub/";

    String JSON_ACCEPT_HEADER = "application/json;charset=utf-8";
    String JSON_CONTENT_TYPE_HEADER = "application/json;charset=utf-8";
    String MERGE_PATCH_CONTENT_TYPE_HEADER = "application/merge-patch+json";
    String JSON_PATCH_CONTENT_TYPE_HEADER = "application/json-patch+json";

    static OffsetDateTime generateOffsetDateTime() {
        return OffsetDateTime.now();
    }

    static String generateRandomString() {
        return RandomStringUtils.randomAlphabetic(10);
    }

    static TimePeriod generateTimePeriod() {
        TimePeriod tp = new TimePeriod();
        tp.setStartDateTime(generateOffsetDateTime());
        tp.setEndDateTime(generateOffsetDateTime().plusHours(3));
        return tp;
    }

    static Quantity generateQuantity() {
        Quantity quantity = new Quantity();
        quantity.setAmount(50f);
        quantity.setUnits("KB");
        return quantity;
    }

    static Integer generateRandomInteger() {
        return new Random().nextInt(10000);
    }

    static <T> String prepareRequestBody(T payload) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper()
                .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS)
                .configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false)
                .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false)
                .configure(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY, true)
                .enable(MapperFeature.ACCEPT_CASE_INSENSITIVE_PROPERTIES);

        JavaTimeModule javaTimeModule = new JavaTimeModule();
        javaTimeModule.addSerializer(OffsetDateTime.class, new ObjectMapperConfiguration.OffsetDateTimeSerializer());
        javaTimeModule.addDeserializer(OffsetDateTime.class, new ObjectMapperConfiguration.OffsetDateTimeDeserializer());
        javaTimeModule.addSerializer(LocalDate.class, new ObjectMapperConfiguration.LocalDateSerializer());
        javaTimeModule.addDeserializer(LocalDate.class, new ObjectMapperConfiguration.LocalDateDeserializer());
        objectMapper.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        objectMapper.registerModule(javaTimeModule);
        return objectMapper.writeValueAsString(payload);
    }

    static Object fillObjectPrimitivesWithDummyData(Object obj, Class<?> typeClass) {
        try {
            for (PropertyDescriptor pd : Introspector.getBeanInfo(typeClass).getPropertyDescriptors()) {
                if (pd.getReadMethod() != null && !"class".equals(pd.getName())) {
                    if (pd.getPropertyType().equals(String.class) && pd.getReadMethod().invoke(obj) == null) {
                        pd.getWriteMethod().invoke(obj, generateRandomString());
                        if (pd.getName().equalsIgnoreCase("href")) {
                            pd.getWriteMethod().invoke(obj, "https://dummyaddress.io/dummy/href/11223344");
                        }
                    } else if (pd.getPropertyType().equals(Integer.class)
                            && pd.getReadMethod().invoke(obj) == null) {
                        pd.getWriteMethod().invoke(obj, generateRandomInteger());
                    } else if (pd.getPropertyType().equals(String.class)
                            && pd.getReadMethod().invoke(obj) == null) {
                        pd.getWriteMethod().invoke(obj, generateOffsetDateTime());
                    } else if (pd.getPropertyType().equals(TimePeriod.class)
                            && pd.getReadMethod().invoke(obj) == null) {
                        pd.getWriteMethod().invoke(obj, generateTimePeriod());
                    } else if (pd.getPropertyType().equals(Quantity.class)
                            && pd.getReadMethod().invoke(obj) == null) {
                        pd.getWriteMethod().invoke(obj, generateQuantity());
                    } else if (pd.getPropertyType().equals(List.class)
                            && pd.getReadMethod().invoke(obj) == null) {
                        Type type =
                                ((ParameterizedType) pd.getReadMethod().getGenericReturnType())
                                        .getActualTypeArguments()[0];
                        String msg =
                                "Please fill child objects first! -> "
                                        + type.getTypeName()
                                        + " parameter should be filled then should be inserted in "
                                        + obj.getClass()
                                        + " instance.";
                        System.out.println("TEST DATA WARNING : " + msg);
                    }
                }
            }
        } catch (IllegalAccessException | IntrospectionException | InvocationTargetException e) {
            e.printStackTrace();
        }
        return obj;
    }

}
