--liquibase formatted sql

--changeset app:003-email-chunks
CREATE TABLE email_chunks (
                              id              BIGSERIAL PRIMARY KEY,
                              email_id        BIGINT NOT NULL REFERENCES emails(id) ON DELETE CASCADE,
                              chunk_index     INT NOT NULL,
                              content         TEXT NOT NULL,
                              embedding       vector(768),
                              embedding_model TEXT,
                              tsv             tsvector GENERATED ALWAYS AS (to_tsvector('english', content)) STORED,
                              UNIQUE (email_id, chunk_index)
);
CREATE INDEX idx_chunks_embedding ON email_chunks USING hnsw (embedding vector_cosine_ops);
CREATE INDEX idx_chunks_tsv       ON email_chunks USING gin (tsv);
--rollback DROP TABLE email_chunks;