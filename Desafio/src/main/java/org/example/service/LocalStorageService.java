package org.example.service;

import org.springframework.core.io.Resource;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Service
@Data
public class LocalStorageService implements StorageService{

    @Value("${storage.local.path}")
    private String path;

    @Override
    public String save(MultipartFile file, Long documentId, Integer version) throws IOException {

        String fileName = documentId + "_v" + version + "_" + file.getOriginalFilename();

        Path target = Paths.get(path).resolve(fileName);

        Files.copy(file.getInputStream(), target);

        return fileName;
    }

    @Override
    public Resource load(String key) {
        return new FileSystemResource(Paths.get(path).resolve(key));
    }
}
