ALTER TABLE ONLY individual ADD COLUMN tenant_id character varying (255);
ALTER TABLE ONLY organization ADD COLUMN tenant_id character varying (255);

comment
on column individual.tenant_id is 'Tenant id of party role';
comment
on column organization.tenant_id is 'Tenant id of role type';
