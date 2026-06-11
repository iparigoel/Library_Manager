package com.example.Library_Manager.DTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateBook {
    private String name;
    private String author;
    private Integer stock;
}
