package com.example.Library_Manager.Service;

import com.example.Library_Manager.DTO.AddBookRequest;
import com.example.Library_Manager.DTO.BookResponse;
import com.example.Library_Manager.DTO.UpdateBook;
import com.example.Library_Manager.Model.Book;
import com.example.Library_Manager.Repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository bookRepository;
    public BookService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    public BookResponse addBook(AddBookRequest book){
        Book b = new Book();
        if(bookRepository.findByName(book.getName()).isPresent()) throw new RuntimeException("Book already exists");
        b.setName(book.getName());
        b.setAuthor(book.getAuthor());
        b.setStock(book.getStock());
        Book savedBook = bookRepository.save(b);
        return new BookResponse(savedBook.getName(), savedBook.getAuthor(), "Book added successfully");
    }

    public List<Book> getBooks(){
        return bookRepository.findAll();
    }

    public String deleteBook(String name){
        Optional<Book> book = bookRepository.findByName(name);
        if(book.isEmpty()) throw new RuntimeException("Book not found");
        bookRepository.deleteByName(name);
        return "Book deleted successfully";
    }

    public BookResponse updateBook(String name, UpdateBook newBook){
        Optional<Book> book = bookRepository.findByName(name);
        if(book.isEmpty()){
            throw new RuntimeException("Book not found");
        }
        Book b = book.get();
        if(newBook.getName() != null) b.setName(newBook.getName());
        if(newBook.getAuthor() != null)b.setAuthor(newBook.getAuthor());
        if(newBook.getStock() != null)b.setStock(newBook.getStock());
        Book savedBook = bookRepository.save(b);
        return new BookResponse(savedBook.getName(), savedBook.getAuthor(), "Book updated successfully");
    }
}
