package org.example.mapper;

import org.example.bean.Document;
import org.example.dto.DocumentRequestDTO;
import org.example.dto.DocumentResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface DocumentMapper {

    Document toEntity(DocumentRequestDTO dto);
    DocumentResponseDTO toDTO(Document entity);
}
