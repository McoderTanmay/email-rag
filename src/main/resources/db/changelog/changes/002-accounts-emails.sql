--liquibase formatted sql

--changeset app:002-accounts
CREATE TABLE accounts (
                          id       SERIAL PRIMARY KEY,
                          email    TEXT NOT NULL UNIQUE,
                          provider TEXT NOT NULL DEFAULT 'gmail'
);
--rollback DROP TABLE accounts;

--changeset app:002-emails
CREATE TABLE emails (
                        id              BIGSERIAL PRIMARY KEY,
                        account_id      INT NOT NULL REFERENCES accounts(id),
                        folder          TEXT NOT NULL,
                        uid_validity    BIGINT NOT NULL,
                        uid             BIGINT NOT NULL,
                        message_id      TEXT,
                        thread_key      TEXT,
                        subject         TEXT,
                        from_name       TEXT,
                        from_address    TEXT,
                        to_addresses    TEXT[],
                        cc_addresses    TEXT[],
                        sent_at         TIMESTAMPTZ,
                        body_text       TEXT,
                        has_attachments BOOLEAN NOT NULL DEFAULT FALSE,
                        UNIQUE (account_id, folder, uid_validity, uid)
);
CREATE INDEX idx_emails_sent_at      ON emails (sent_at);
CREATE INDEX idx_emails_from_address ON emails (from_address);
CREATE UNIQUE INDEX uq_emails_account_message_id
    ON emails (account_id, message_id) WHERE message_id IS NOT NULL;
--rollback DROP TABLE emails;