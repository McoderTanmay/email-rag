package com.email.summerizer.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.List;

@Entity
@Table(name = "emails")
@Getter @Setter @NoArgsConstructor
public class Email {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer accountId;                 // plain FK column, no relationship mapping

    @Column(nullable = false)
    private String folder;

    @Column(nullable = false)
    private Long uidValidity;

    @Column(nullable = false)
    private Long uid;

    private String messageId;
    private String threadKey;
    private String subject;
    private String fromName;
    private String fromAddress;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(columnDefinition = "text[]")
    private List<String> toAddresses;

    @JdbcTypeCode(SqlTypes.ARRAY)
    @Column(columnDefinition = "text[]")
    private List<String> ccAddresses;

    private Instant sentAt;                    // TIMESTAMPTZ

    @Column(columnDefinition = "text")
    private String bodyText;

    @Column(nullable = false)
    private boolean hasAttachments;
}
