--liquibase formatted sql

--changeset app:005-chat
CREATE TABLE conversations (
                               id         UUID PRIMARY KEY,
                               title      TEXT,
                               created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
                               updated_at TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE chat_messages (
                               id              BIGSERIAL PRIMARY KEY,
                               conversation_id UUID NOT NULL REFERENCES conversations(id) ON DELETE CASCADE,
                               role            TEXT NOT NULL CHECK (role IN ('user', 'assistant')),
                               content         TEXT NOT NULL,
                               model           TEXT,
                               debug           JSONB,
                               created_at      TIMESTAMPTZ NOT NULL DEFAULT now()
);

CREATE TABLE chat_message_emails (
                                     message_id BIGINT NOT NULL REFERENCES chat_messages(id) ON DELETE CASCADE,
                                     email_id   BIGINT NOT NULL REFERENCES emails(id),
                                     PRIMARY KEY (message_id, email_id)
);
--rollback DROP TABLE chat_message_emails; DROP TABLE chat_messages; DROP TABLE conversations;