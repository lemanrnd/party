CREATE TABLE attachment_ref_or_value (
    entity_id character varying(255) NOT NULL,
    attachment_type character varying(255),
    base_type character varying(255),
    content character varying(255),
    description character varying(255),
    href character varying(255),
    id character varying(255),
    mime_type character varying(255),
    name character varying(255),
    referred_type character varying(255),
    schema_location character varying(255),
    amount real,
    units character varying(255),
    type character varying(255),
    url character varying(255),
    end_date_time timestamp without time zone,
    start_date_time timestamp without time zone,
    individual_id character varying(255),
    organization_id character varying(255)
);

CREATE TABLE characteristic (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    name character varying(255) NOT NULL,
    schema_location character varying(255),
    type character varying(255),
    value character varying(255) NOT NULL,
    value_type character varying(255),
    individual_id character varying(255),
    organization_id character varying(255)
);

CREATE TABLE contact_medium (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    medium_type character varying(255),
    preferred boolean,
    schema_location character varying(255),
    type character varying(255),
    end_date_time timestamp without time zone,
    start_date_time timestamp without time zone,
    medium_characteristic_id character varying(255),
    individual_id character varying(255),
    organization_id character varying(255)
);

CREATE TABLE disability (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    disability_code character varying(255) NOT NULL,
    disability_name character varying(255) NOT NULL,
    schema_location character varying(255),
    type character varying(255),
    end_date_time timestamp without time zone,
    start_date_time timestamp without time zone,
    individual_id character varying(255)
);

CREATE TABLE event_entity (
    id character varying(255) NOT NULL,
    event character varying(255),
    response_code integer
);


CREATE TABLE event_subscription (
    id character varying(255) NOT NULL,
    callback character varying(255) NOT NULL,
    query character varying(255)
);

CREATE TABLE external_reference (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    external_reference_type character varying(255) NOT NULL,
    id character varying(255) NOT NULL,
    name character varying(255) NOT NULL,
    schema_location character varying(255),
    type character varying(255),
    individual_id character varying(255),
    organization_id character varying(255)
);

CREATE TABLE i18nmessage_source (
    id uuid NOT NULL,
    domain character varying(255),
    http_status character varying(255),
    key character varying(255),
    language character varying(255),
    msg_type character varying(255),
    title character varying(255),
    type character varying(255),
    value character varying(255)
);


CREATE TABLE individual (
    id character varying(255) NOT NULL,
    create_date timestamp without time zone,
    created_by character varying(255),
    last_modified_by character varying(255),
    update_date timestamp without time zone,
    aristocratic_title character varying(255),
    base_type character varying(255),
    birth_date timestamp without time zone,
    country_of_birth character varying(255),
    death_date timestamp without time zone,
    family_name character varying(255) NOT NULL,
    family_name_prefix character varying(255),
    formatted_name character varying(255),
    full_name character varying(255),
    gender character varying(255),
    generation character varying(255),
    given_name character varying(255) NOT NULL,
    legal_name character varying(255),
    location character varying(255),
    marital_status character varying(255),
    middle_name character varying(255),
    nationality character varying(255),
    place_of_birth character varying(255),
    preferred_given_name character varying(255),
    schema_location character varying(255),
    status integer,
    title character varying(255),
    type character varying(255)
);

CREATE TABLE individual_identification (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    identification_id character varying(255) NOT NULL,
    identification_type character varying(255) NOT NULL,
    issuing_authority character varying(255),
    issuing_date timestamp without time zone,
    schema_location character varying(255),
    type character varying(255),
    end_date_time timestamp without time zone,
    start_date_time timestamp without time zone,
    attachment_ref_or_value_id character varying(255),
    individual_id character varying(255)
);

CREATE TABLE individual_other_name (
    entity_id character varying(255) NOT NULL,
    aristocratic_title character varying(255),
    base_type character varying(255),
    family_name character varying(255),
    family_name_prefix character varying(255),
    formatted_name character varying(255),
    full_name character varying(255),
    generation character varying(255),
    given_name character varying(255),
    legal_name character varying(255),
    middle_name character varying(255),
    preferred_given_name character varying(255),
    schema_location character varying(255),
    title character varying(255),
    type character varying(255),
    end_date_time timestamp without time zone,
    start_date_time timestamp without time zone,
    individual_id character varying(255)
);

CREATE TABLE language_ability (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    is_favourite_language boolean,
    language_code character varying(255) NOT NULL,
    language_name character varying(255) NOT NULL,
    listening_proficiency character varying(255),
    reading_proficiency character varying(255),
    schema_location character varying(255),
    speaking_proficiency character varying(255),
    type character varying(255),
    end_date_time timestamp without time zone,
    start_date_time timestamp without time zone,
    writing_proficiency character varying(255),
    individual_id character varying(255)
);

CREATE TABLE market_segment_ref (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    description character varying(255),
    href character varying(255),
    id character varying(255) NOT NULL,
    is_root boolean,
    name character varying(255),
    parent_id character varying(255),
    schema_location character varying(255),
    type character varying(255),
    individual_id character varying(255),
    organization_id character varying(255)
);

CREATE TABLE medium_characteristic (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    building_number character varying(255),
    city character varying(255),
    contact_type character varying(255),
    country character varying(255),
    email_address character varying(255),
    fax_number character varying(255),
    locality character varying(255),
    phone_number character varying(255),
    post_code character varying(255),
    schema_location character varying(255),
    social_network_id character varying(255),
    state_or_province character varying(255),
    street1 character varying(255),
    street2 character varying(255),
    town character varying(255),
    type character varying(255),
    unit_number character varying(255)
);

CREATE TABLE organization (
    id character varying(255) NOT NULL,
    create_date timestamp without time zone,
    created_by character varying(255),
    last_modified_by character varying(255),
    update_date timestamp without time zone,
    base_type character varying(255),
    end_date_time timestamp without time zone,
    start_date_time timestamp without time zone,
    is_head_office boolean,
    is_legal_entity boolean,
    name character varying(255),
    name_type character varying(255),
    organization_type character varying(255),
    schema_location character varying(255),
    status integer,
    trading_name character varying(255) NOT NULL,
    type character varying(255),
    organization_parent_relationship_id character varying(255)
);


CREATE TABLE organization_child_relationship (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    relationship_type character varying(255) NOT NULL,
    schema_location character varying(255),
    type character varying(255),
    organization_ref_id character varying(255) NOT NULL,
    organization_id character varying(255)
);

CREATE TABLE organization_identification (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    identification_id character varying(255) NOT NULL,
    identification_type character varying(255) NOT NULL,
    issuing_authority character varying(255),
    issuing_date timestamp without time zone,
    schema_location character varying(255),
    type character varying(255),
    end_date_time timestamp without time zone,
    start_date_time timestamp without time zone,
    attachment_ref_or_value_id character varying(255),
    organization_id character varying(255)
);


CREATE TABLE organization_other_name (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    name character varying(255),
    name_type character varying(255),
    schema_location character varying(255),
    trading_name character varying(255),
    type character varying(255),
    end_date_time timestamp without time zone,
    start_date_time timestamp without time zone,
    organization_id character varying(255)
);



CREATE TABLE organization_parent_relationship (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    relationship_type character varying(255) NOT NULL,
    schema_location character varying(255),
    type character varying(255),
    organization_ref_id character varying(255) NOT NULL
);


CREATE TABLE organization_ref (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    href character varying(255),
    id character varying(255) NOT NULL,
    name character varying(255),
    referred_type character varying(255),
    schema_location character varying(255),
    type character varying(255)
);



CREATE TABLE party_credit_profile (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    credit_agency_name character varying(255) NOT NULL,
    credit_agency_type character varying(255),
    rating_reference character varying(255),
    rating_score integer NOT NULL,
    schema_location character varying(255),
    type character varying(255),
    end_date_time timestamp without time zone,
    start_date_time timestamp without time zone,
    individual_id character varying(255),
    organization_id character varying(255)
);


CREATE TABLE related_party (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    href character varying(255),
    id character varying(255) NOT NULL,
    name character varying(255),
    referred_type character varying(255),
    role character varying(255) NOT NULL,
    schema_location character varying(255),
    type character varying(255),
    individual_id character varying(255),
    organization_id character varying(255)
);


CREATE TABLE skill (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    comment character varying(255),
    evaluated_level character varying(255),
    schema_location character varying(255),
    skill_code character varying(255) NOT NULL,
    skill_name character varying(255) NOT NULL,
    type character varying(255),
    end_date_time timestamp without time zone,
    start_date_time timestamp without time zone,
    individual_id character varying(255)
);

CREATE TABLE tax_definition (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    id character varying(255) NOT NULL,
    name character varying(255),
    referred_type character varying(255),
    schema_location character varying(255),
    tax_type character varying(255) NOT NULL,
    type character varying(255),
    tax_exemption_certificate_id character varying(255)
);



CREATE TABLE tax_exemption_certificate (
    entity_id character varying(255) NOT NULL,
    base_type character varying(255),
    id character varying(255) NOT NULL,
    schema_location character varying(255),
    type character varying(255),
    end_date_time timestamp without time zone,
    start_date_time timestamp without time zone,
    attachment_ref_or_value_id character varying(255),
    individual_id character varying(255),
    organization_id character varying(255)
);


ALTER TABLE ONLY attachment_ref_or_value
    ADD CONSTRAINT attachment_ref_or_value_pkey PRIMARY KEY (entity_id);


ALTER TABLE ONLY characteristic
    ADD CONSTRAINT characteristic_pkey PRIMARY KEY (entity_id);


ALTER TABLE ONLY contact_medium
    ADD CONSTRAINT contact_medium_pkey PRIMARY KEY (entity_id);


ALTER TABLE ONLY disability
    ADD CONSTRAINT disability_pkey PRIMARY KEY (entity_id);


ALTER TABLE ONLY event_entity
    ADD CONSTRAINT event_entity_pkey PRIMARY KEY (id);



ALTER TABLE ONLY event_subscription
    ADD CONSTRAINT event_subscription_pkey PRIMARY KEY (id);



ALTER TABLE ONLY external_reference
    ADD CONSTRAINT external_reference_pkey PRIMARY KEY (entity_id);



ALTER TABLE ONLY i18nmessage_source
    ADD CONSTRAINT i18nmessage_source_pkey PRIMARY KEY (id);



ALTER TABLE ONLY individual_identification
    ADD CONSTRAINT individual_identification_pkey PRIMARY KEY (entity_id);



ALTER TABLE ONLY individual_other_name
    ADD CONSTRAINT individual_other_name_pkey PRIMARY KEY (entity_id);


ALTER TABLE ONLY individual
    ADD CONSTRAINT individual_pkey PRIMARY KEY (id);


ALTER TABLE ONLY language_ability
    ADD CONSTRAINT language_ability_pkey PRIMARY KEY (entity_id);


ALTER TABLE ONLY market_segment_ref
    ADD CONSTRAINT market_segment_ref_pkey PRIMARY KEY (entity_id);



ALTER TABLE ONLY medium_characteristic
    ADD CONSTRAINT medium_characteristic_pkey PRIMARY KEY (entity_id);



ALTER TABLE ONLY organization_child_relationship
    ADD CONSTRAINT organization_child_relationship_pkey PRIMARY KEY (entity_id);



ALTER TABLE ONLY organization_identification
    ADD CONSTRAINT organization_identification_pkey PRIMARY KEY (entity_id);



ALTER TABLE ONLY organization_other_name
    ADD CONSTRAINT organization_other_name_pkey PRIMARY KEY (entity_id);



ALTER TABLE ONLY organization_parent_relationship
    ADD CONSTRAINT organization_parent_relationship_pkey PRIMARY KEY (entity_id);



ALTER TABLE ONLY organization
    ADD CONSTRAINT organization_pkey PRIMARY KEY (id);



ALTER TABLE ONLY organization_ref
    ADD CONSTRAINT organization_ref_pkey PRIMARY KEY (entity_id);



ALTER TABLE ONLY party_credit_profile
    ADD CONSTRAINT party_credit_profile_pkey PRIMARY KEY (entity_id);



ALTER TABLE ONLY related_party
    ADD CONSTRAINT related_party_pkey PRIMARY KEY (entity_id);


ALTER TABLE ONLY skill
    ADD CONSTRAINT skill_pkey PRIMARY KEY (entity_id);



ALTER TABLE ONLY tax_definition
    ADD CONSTRAINT tax_definition_pkey PRIMARY KEY (entity_id);



ALTER TABLE ONLY tax_exemption_certificate
    ADD CONSTRAINT tax_exemption_certificate_pkey PRIMARY KEY (entity_id);


ALTER TABLE ONLY attachment_ref_or_value
    ADD CONSTRAINT fk_attachment_ref_or_value_individual FOREIGN KEY (individual_id) REFERENCES individual(id);


ALTER TABLE ONLY attachment_ref_or_value
    ADD CONSTRAINT fk_attachment_ref_or_value_organization FOREIGN KEY (organization_id) REFERENCES organization(id);


ALTER TABLE ONLY characteristic
    ADD CONSTRAINT fk_characteristic_organization FOREIGN KEY (organization_id) REFERENCES organization(id);



ALTER TABLE ONLY contact_medium
    ADD CONSTRAINT fk_contact_medium_characteristic FOREIGN KEY (medium_characteristic_id) REFERENCES medium_characteristic(entity_id);



ALTER TABLE ONLY contact_medium
    ADD CONSTRAINT fk_contact_medium_individual FOREIGN KEY (individual_id) REFERENCES individual(id);


ALTER TABLE ONLY contact_medium
    ADD CONSTRAINT fk_contact_medium_organization FOREIGN KEY (organization_id) REFERENCES organization(id);



ALTER TABLE ONLY disability
    ADD CONSTRAINT fk_disability_individual FOREIGN KEY (individual_id) REFERENCES individual(id);


ALTER TABLE ONLY external_reference
    ADD CONSTRAINT fk_external_reference_individual FOREIGN KEY (individual_id) REFERENCES individual(id);


ALTER TABLE ONLY external_reference
    ADD CONSTRAINT fk_external_reference_organization FOREIGN KEY (organization_id) REFERENCES organization(id);


ALTER TABLE ONLY individual_identification
    ADD CONSTRAINT fk_individual_identification_attachment_ref_or_value FOREIGN KEY (attachment_ref_or_value_id) REFERENCES attachment_ref_or_value(entity_id);



ALTER TABLE ONLY individual_identification
    ADD CONSTRAINT fk_individual_identification_individual FOREIGN KEY (individual_id) REFERENCES individual(id);


ALTER TABLE ONLY individual_other_name
    ADD CONSTRAINT fk_individual_other_name_individual FOREIGN KEY (individual_id) REFERENCES individual(id);


ALTER TABLE ONLY tax_exemption_certificate
    ADD CONSTRAINT fk_individual_tax_exemption_certificate_individual FOREIGN KEY (individual_id) REFERENCES individual(id);


ALTER TABLE ONLY language_ability
    ADD CONSTRAINT fk_language_ability_individual FOREIGN KEY (individual_id) REFERENCES individual(id);


ALTER TABLE ONLY market_segment_ref
    ADD CONSTRAINT fk_market_segment_ref_individual FOREIGN KEY (individual_id) REFERENCES individual(id);


ALTER TABLE ONLY market_segment_ref
    ADD CONSTRAINT fk_market_segment_ref_organization FOREIGN KEY (organization_id) REFERENCES organization(id);



ALTER TABLE ONLY organization_child_relationship
    ADD CONSTRAINT fk_organization_child_relationship_organization FOREIGN KEY (organization_id) REFERENCES organization(id);


ALTER TABLE ONLY organization_child_relationship
    ADD CONSTRAINT fk_organization_child_relationship_organization_ref FOREIGN KEY (organization_ref_id) REFERENCES organization_ref(entity_id);



ALTER TABLE ONLY organization_identification
    ADD CONSTRAINT fk_organization_identification_attachment_ref_or_value FOREIGN KEY (attachment_ref_or_value_id) REFERENCES attachment_ref_or_value(entity_id);



ALTER TABLE ONLY organization_identification
    ADD CONSTRAINT fk_organization_identification_organization FOREIGN KEY (organization_id) REFERENCES organization(id);


ALTER TABLE ONLY organization
    ADD CONSTRAINT fk_organization_organization_parent_relationship FOREIGN KEY (organization_parent_relationship_id) REFERENCES organization_parent_relationship(entity_id);



ALTER TABLE ONLY organization_other_name
    ADD CONSTRAINT fk_organization_other_name_organization FOREIGN KEY (organization_id) REFERENCES organization(id);



ALTER TABLE ONLY organization_parent_relationship
    ADD CONSTRAINT fk_organization_parent_relationship_organization_ref FOREIGN KEY (organization_ref_id) REFERENCES organization_ref(entity_id);



ALTER TABLE ONLY characteristic
    ADD CONSTRAINT fk_party_characteristic_individual FOREIGN KEY (individual_id) REFERENCES individual(id);


ALTER TABLE ONLY party_credit_profile
    ADD CONSTRAINT fk_party_credit_profile_contact_medium FOREIGN KEY (individual_id) REFERENCES individual(id);

ALTER TABLE ONLY party_credit_profile
    ADD CONSTRAINT fk_party_credit_profile_organization FOREIGN KEY (organization_id) REFERENCES organization(id);


ALTER TABLE ONLY related_party
    ADD CONSTRAINT fk_related_party_individual FOREIGN KEY (individual_id) REFERENCES individual(id);

ALTER TABLE ONLY related_party
    ADD CONSTRAINT fk_related_party_organization FOREIGN KEY (organization_id) REFERENCES organization(id);


ALTER TABLE ONLY skill
    ADD CONSTRAINT fk_skill_individual FOREIGN KEY (individual_id) REFERENCES individual(id);


ALTER TABLE ONLY tax_exemption_certificate
    ADD CONSTRAINT fk_tax_exemption_certificate_attachment_ref_or_value FOREIGN KEY (attachment_ref_or_value_id) REFERENCES attachment_ref_or_value(entity_id);



ALTER TABLE ONLY tax_exemption_certificate
    ADD CONSTRAINT fk_tax_exemption_certificate_organization FOREIGN KEY (organization_id) REFERENCES organization(id);


ALTER TABLE ONLY tax_definition
    ADD CONSTRAINT fk_tax_exemption_certificate_tax_definition FOREIGN KEY (tax_exemption_certificate_id) REFERENCES tax_exemption_certificate(entity_id);
