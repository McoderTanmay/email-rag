package com.email.summerizer.models;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class SyncStateId implements Serializable {
    private Integer accountId;
    private String folder;
}
