package org.example.bean;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "document_versions")
@Builder
public class DocumentVersion {
    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private Document document;

    private String fileKey;
    private String uploadedBy;
    private LocalDateTime uploadedAt;
    private Integer versionNumber;
}
