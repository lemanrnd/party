ALTER TABLE ONLY individual ALTER revision SET DEFAULT 1;
ALTER TABLE ONLY organization ALTER revision SET DEFAULT 1;

UPDATE individual SET revision=1 WHERE revision IS NULL;
UPDATE organization SET revision=1 WHERE revision IS NULL;
