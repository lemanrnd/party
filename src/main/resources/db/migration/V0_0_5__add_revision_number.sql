ALTER TABLE ONLY individual ADD COLUMN revision bigint;
ALTER TABLE ONLY organization ADD COLUMN revision bigint;

comment on column individual.revision is 'Revision number of individual';
comment on column organization.revision is 'Revision number of organization';
