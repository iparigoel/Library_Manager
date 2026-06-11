package com.example.Library_Manager.DTO;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddBookRequest {
    @NotBlank
    private String name;
    @NotBlank
    private String author;
    @Min(1)
    private int stock;
}
