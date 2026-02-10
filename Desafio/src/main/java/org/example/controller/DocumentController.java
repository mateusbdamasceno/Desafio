package org.example.controller;

import lombok.RequiredArgsConstructor;
import org.example.dto.DocumentRequestDTO;
import org.example.dto.DocumentResponseDTO;
import org.example.service.DocumentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/documents")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentService service;

    @PostMapping
    public DocumentResponseDTO create(
            @RequestBody DocumentRequestDTO dto,
            Principal principal
    ) {
        return service.create(dto, principal.getName());
    }
}
