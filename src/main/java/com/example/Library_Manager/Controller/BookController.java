package com.example.Library_Manager.Controller;

import com.example.Library_Manager.DTO.AddBookRequest;
import com.example.Library_Manager.DTO.BookResponse;
import com.example.Library_Manager.DTO.UpdateBook;
import com.example.Library_Manager.Model.Book;
import com.example.Library_Manager.Service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
    private final BookService bookService;
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<BookResponse> addBook(@Valid @RequestBody AddBookRequest book){
        return ResponseEntity.ok(bookService.addBook(book));
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks(){
        return ResponseEntity.ok(bookService.getBooks());
    }

    @DeleteMapping("/{name}")
    public ResponseEntity<String> deleteBook(@PathVariable("name") String name){
        return ResponseEntity.ok(bookService.deleteBook(name));
    }

    @PutMapping("/{name}")
    public ResponseEntity<BookResponse> updateBook(@PathVariable("name") String name, @RequestBody UpdateBook newBook){
        return ResponseEntity.ok(bookService.updateBook(name, newBook));
    }

}
