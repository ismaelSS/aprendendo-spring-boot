package com.ismaelss.devdojo.requests;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AnimePostRequestBody {
    @NotBlank(message = "The anime name is required.")
    private String name;
}
