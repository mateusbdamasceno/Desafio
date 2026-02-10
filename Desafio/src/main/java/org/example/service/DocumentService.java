package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.bean.Document;
import org.example.bean.DocumentStatusEnum;
import org.example.dto.DocumentRequestDTO;
import org.example.dto.DocumentResponseDTO;
import org.example.mapper.DocumentMapper;
import org.example.repository.DocumentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final DocumentRepository repository;
    private final DocumentMapper mapper;

    public DocumentResponseDTO create(DocumentRequestDTO dto, String owner) {

        Document doc = mapper.toEntity(dto);
        doc.setOwner(owner);
        doc.setStatus(DocumentStatusEnum.DRAFT);
        doc.setCreatedAt(LocalDateTime.now());

        return mapper.toDTO(repository.save(doc));
    }
}
