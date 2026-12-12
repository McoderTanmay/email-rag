package com.email.summerizer.models;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.Instant;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "chat_messages")
@Getter @Setter @NoArgsConstructor
public class ChatMessage {

    public static final String USER = "user";
    public static final String ASSISTANT = "assistant";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private UUID conversationId;

    @Column(nullable = false)
    private String role;                       // "user" or "assistant" (matches the CHECK constraint)

    @Column(nullable = false, columnDefinition = "text")
    private String content;

    private String model;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> debug;         // generated filters, tool calls

    @CreationTimestamp
    private Instant createdAt;

    @ElementCollection
    @CollectionTable(name = "chat_message_emails",
            joinColumns = @JoinColumn(name = "message_id"))
    @Column(name = "email_id")
    private Set<Long> emailIds = new HashSet<>();
}