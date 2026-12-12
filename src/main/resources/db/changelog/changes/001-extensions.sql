--liquibase formatted sql

--changeset app:001-vector-extension
CREATE EXTENSION IF NOT EXISTS vector;
--rollback DROP EXTENSION IF EXISTS vector;