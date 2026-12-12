--liquibase formatted sql

--changeset app:004-sync-state
CREATE TABLE sync_state (
                            account_id         INT NOT NULL REFERENCES accounts(id),
                            folder             TEXT NOT NULL,
                            uid_validity       BIGINT,
                            last_uid           BIGINT,
                            oldest_synced_date TIMESTAMPTZ,
                            PRIMARY KEY (account_id, folder)
);
--rollback DROP TABLE sync_state;