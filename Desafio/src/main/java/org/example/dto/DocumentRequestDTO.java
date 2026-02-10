package org.example.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class DocumentRequestDTO {

    @NotBlank
    @NotNull
    private String title;

    private String description;

    private List<String> tags;
}
