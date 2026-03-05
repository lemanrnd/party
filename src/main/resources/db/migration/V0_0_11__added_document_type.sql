ALTER TABLE ONLY attachment_ref_or_value ADD COLUMN document_type character varying(255);

comment on column attachment_ref_or_value.document_type is 'The type of the document';