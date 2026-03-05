CREATE TABLE related_place_ref
(
    entity_id character varying(255) NOT NULL,
    id character varying(255),
    href character varying(255),
    name character varying(255),
    role character varying(255) NOT NULL,
    base_type character varying(255),
    type character varying(255),
    referred_type character varying(255),
    schema_location character varying(255),
    medium_characteristic_id character varying(255)
);

ALTER TABLE ONLY related_place_ref
    ADD CONSTRAINT fk_related_place_ref_medium_characteristic FOREIGN KEY (medium_characteristic_id) REFERENCES medium_characteristic(entity_id);
