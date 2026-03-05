ALTER TABLE ONLY individual_identification ADD COLUMN issuing_country character varying(255);

comment on column individual_identification.issuing_country is 'Issuing country of the identification';
