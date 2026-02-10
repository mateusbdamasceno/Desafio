package org.example.service;

import org.example.bean.Document;
import org.example.bean.DocumentStatusEnum;
import org.example.dto.DocumentRequestDTO;
import org.example.dto.DocumentResponseDTO;
import org.example.mapper.DocumentMapper;
import org.example.repository.DocumentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DocumentServiceTest {

    @Mock
    private DocumentRepository repository;

    @Mock
    private DocumentMapper mapper;

    @InjectMocks
    private DocumentService service;

    @Test
    void shouldCreateDocument() {

        DocumentRequestDTO request = new DocumentRequestDTO();
        request.setTitle("Contrato");

        Document entity = new Document();
        entity.setTitle("Contrato");

        Document saved = new Document();
        saved.setTitle("Contrato");
        saved.setStatus(DocumentStatusEnum.DRAFT);

        DocumentResponseDTO response = DocumentResponseDTO.builder()
                .title("Contrato")
                .build();

        when(mapper.toEntity(request)).thenReturn(entity);
        when(repository.save(any())).thenReturn(saved);
        when(mapper.toDTO(saved)).thenReturn(response);

        DocumentResponseDTO result = service.create(request, "mateus");

        assertEquals("Contrato", result.getTitle());

        verify(repository).save(any());
    }

    @Test
    void shouldSetDraftStatusWhenCreating() {

        DocumentRequestDTO dto = new DocumentRequestDTO();
        dto.setTitle("Doc");

        Document entity = new Document();

        when(mapper.toEntity(dto)).thenReturn(entity);
        when(repository.save(any())).thenReturn(entity);
//        when(mapper.toDTO(any())).thenReturn(new DocumentResponseDTO());

        service.create(dto, "mateus");

        assertEquals(DocumentStatusEnum.DRAFT, entity.getStatus());
    }
}
