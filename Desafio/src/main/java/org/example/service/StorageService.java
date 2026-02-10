package org.example.service;

import org.springframework.web.multipart.MultipartFile;
import org.springframework.core.io.Resource;

import java.io.IOException;

public interface StorageService {

    String save(MultipartFile file, Long documentId, Integer version) throws IOException;

    Resource load(String key);
}
