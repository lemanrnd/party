ALTER TABLE individual DROP COLUMN status;
ALTER TABLE organization DROP COLUMN status;

ALTER TABLE individual ADD COLUMN status character varying(255);
ALTER TABLE organization ADD COLUMN status character varying(255);
