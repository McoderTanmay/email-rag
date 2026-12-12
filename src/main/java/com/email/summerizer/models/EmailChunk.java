package com.email.summerizer.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Array;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

@Entity
@Table(name = "email_chunks")
@Getter @Setter @NoArgsConstructor
public class EmailChunk {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long emailId;

    @Column(nullable = false)
    private Integer chunkIndex;

    @Column(nullable = false, columnDefinition = "text")
    private String content;

    @JdbcTypeCode(SqlTypes.VECTOR)
    @Array(length = 768)                       // nomic-embed-text dimension
    private float[] embedding;

    private String embeddingModel;

    // "tsv" (generated tsvector) is intentionally not mapped: it is only used in native search SQL
}
