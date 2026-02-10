import org.example.bean.Document;
import org.example.bean.DocumentVersion;
import org.example.repository.DocumentVersionRepository;
import org.example.service.StorageService;
import org.example.service.VersionService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VersionServiceTest {

    @Mock
    private DocumentVersionRepository repository;

    @Mock
    private StorageService storageService;

    @InjectMocks
    private VersionService service;

    @Test
    void shouldCreateNewVersion() throws IOException {

        Document document = new Document();
        document.setId(1L);

        MultipartFile file = new MockMultipartFile(
                "file",
                "arquivo.pdf",
                "application/pdf",
                "conteudo".getBytes()
        );

        DocumentVersion lastVersion = new DocumentVersion();
        lastVersion.setVersionNumber(1);

        when(repository.findTopByDocumentOrderByVersionNumberDesc(document))
                .thenReturn(Optional.of(lastVersion));

        when(storageService.save(any(), any(), any()))
                .thenReturn("fileKey");

        service.upload(document, file, "mateus");

        verify(repository).save(any());
    }
}
