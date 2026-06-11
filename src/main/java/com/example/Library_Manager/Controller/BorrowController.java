package com.example.Library_Manager.Controller;

import com.example.Library_Manager.DTO.BorrowBook;
import com.example.Library_Manager.DTO.BorrowResponse;
import com.example.Library_Manager.DTO.ReturnBook;
import com.example.Library_Manager.Service.BorrowService;
import org.springframework.security.core.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/borrows")
public class BorrowController {
    private final BorrowService borrowService;
    public BorrowController(BorrowService borrowService){
        this.borrowService = borrowService;
    }
    @PostMapping
    public ResponseEntity<BorrowResponse> borrowBook(@RequestBody BorrowBook borrowBook, Authentication authentication){
        String username = authentication.getName();
        return ResponseEntity.ok(borrowService.borrowBook(borrowBook, username));
    }

    @PostMapping("/returns")
    public ResponseEntity<BorrowResponse> returnBook(@RequestBody ReturnBook returnBook, Authentication authentication){
        String username = authentication.getName();
        return ResponseEntity.ok(borrowService.returnBook(returnBook, username));
    }
}