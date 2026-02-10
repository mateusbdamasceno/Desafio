package org.example.bean;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "documents")
public class Document {

    @Id
    @GeneratedValue
    private Long id;

    private String title;
    private String description;

    @ElementCollection
    @CollectionTable(
            name = "document_tags",
            joinColumns = @JoinColumn(name = "document_id")
    )
    @Column(name = "tag")
    private List<String> tags;

    private String owner;

    @Enumerated(EnumType.STRING)
    private DocumentStatusEnum status;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
