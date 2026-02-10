package org.example.dto;

import lombok.Builder;
import lombok.Data;
import org.example.bean.DocumentStatusEnum;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class DocumentResponseDTO {
    private Long id;
    private String title;
    private String description;
    private List<String> tags;
    private String owner;
    private DocumentStatusEnum status;
    private LocalDateTime createdAt;
}
