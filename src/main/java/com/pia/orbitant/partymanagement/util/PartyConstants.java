package com.pia.orbitant.partymanagement.util;

@SuppressWarnings("java:S1214")
public interface PartyConstants {

    // Rest Resources
    String INDIVIDUAL_END_POINT_RESOURCE = "individual";
    String ORGANIZATION_END_POINT_RESOURCE = "organization";

    // HTTP Header Fields
    String REST_HEADER_X_TOTAL_COUNT = "X-Total-Count";
    String REST_HEADER_CONTENT_RANGE = "Content-Range";
    String REST_HEADER_LINK = "Link";

    String ORGANIZATION_EXIST = "Requested organization already exists! id => ";
    String INDIVIDUAL_EXIST = "Requested individual already exists! id => ";

}
