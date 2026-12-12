package com.email.summerizer.models;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "sync_state")
@Getter
@Setter @NoArgsConstructor
public class SyncState {

    @EmbeddedId
    private SyncStateId id;

    private Long uidValidity;
    private Long lastUid;
    private Instant oldestSyncedDate;
}