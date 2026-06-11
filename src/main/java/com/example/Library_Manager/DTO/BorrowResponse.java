package com.example.Library_Manager.DTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BorrowResponse {
    private Long borrowId;
    private String username;
    private String bookName;
    private LocalDate dueDate;
    private int fineAmount;
    private String message;
}
