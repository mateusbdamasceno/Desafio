package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.bean.Document;
import org.example.bean.DocumentVersion;
import org.example.repository.DocumentVersionRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class VersionService {

    private final DocumentVersionRepository repository;
    private final StorageService storageService;

    public void upload(Document document, MultipartFile file, String username) throws IOException {

        int version = repository
                .findTopByDocumentOrderByVersionNumberDesc(document)
                .map(v -> v.getVersionNumber() + 1)
                .orElse(1);

        String key = storageService.save(file, document.getId(), version);

        repository.save(
                DocumentVersion.builder()
                        .document(document)
                        .fileKey(key)
                        .uploadedBy(username)
                        .uploadedAt(LocalDateTime.now())
                        .versionNumber(version)
                        .build()
        );
    }
}
