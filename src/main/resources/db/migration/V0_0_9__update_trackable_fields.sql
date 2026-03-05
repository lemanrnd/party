ALTER TABLE individual RENAME COLUMN create_date TO created_date;
ALTER TABLE individual RENAME COLUMN update_date TO updated_date;
ALTER TABLE individual RENAME COLUMN last_modified_by TO updated_by;

ALTER TABLE organization RENAME COLUMN create_date TO created_date;
ALTER TABLE organization RENAME COLUMN update_date TO updated_date;
ALTER TABLE organization RENAME COLUMN last_modified_by TO updated_by;
