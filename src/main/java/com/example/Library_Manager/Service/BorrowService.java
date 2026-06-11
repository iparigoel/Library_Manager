package com.example.Library_Manager.Service;

import com.example.Library_Manager.DTO.BookResponse;
import com.example.Library_Manager.DTO.BorrowBook;
import com.example.Library_Manager.DTO.BorrowResponse;
import com.example.Library_Manager.DTO.ReturnBook;
import com.example.Library_Manager.Model.Book;
import com.example.Library_Manager.Model.Borrow;
import com.example.Library_Manager.Model.User;
import com.example.Library_Manager.Repository.BookRepository;
import com.example.Library_Manager.Repository.BorrowRepository;
import com.example.Library_Manager.Repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

@Service
public class BorrowService {
    private final BorrowRepository borrowRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    public BorrowService(BorrowRepository borrowRepository, BookRepository bookRepository, UserRepository userRepository){
        this.borrowRepository = borrowRepository;
        this.bookRepository = bookRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public BorrowResponse borrowBook(BorrowBook borrowBook, String username){
        Optional<Book> book = bookRepository.findById(borrowBook.getBookId());
        if(book.isEmpty())throw new RuntimeException("Book not found");
        Book b = book.get();
        Optional<User> user = userRepository.findByUsername(username);
        if(user.isEmpty()) throw new RuntimeException("User not found");
        User u = user.get();
        if(b.getStock() <= 0)throw new RuntimeException("Book out of stock");
        if(borrowRepository.existsByUserAndBookAndReturnedFalse(u, b)){
            throw new RuntimeException("Book already borrowed");
        }
        b.setStock(b.getStock() - 1);
        bookRepository.save(b);
        Borrow borrow = new Borrow();
        borrow.setIssueDate(LocalDate.now());
        borrow.setDueDate(LocalDate.now().plusDays(14));
        borrow.setBook(b);
        borrow.setUser(u);
        borrow.setReturned(false);
        borrow.setFineAmount(0);
        Borrow saved = borrowRepository.save(borrow);
        return new BorrowResponse(saved.getId(), saved.getUser().getUsername(), saved.getBook().getName(), saved.getDueDate(),  saved.getFineAmount(), "Book issued");
    }

    @Transactional
    public BorrowResponse returnBook(ReturnBook returnBook, String username){
        if(returnBook.getId() == null) throw new RuntimeException("Return Id is required");
        Optional<Borrow> borrow = borrowRepository.findById(returnBook.getId());
        if(borrow.isEmpty())throw new RuntimeException("Borrow details not found");
        Borrow b = borrow.get();
        if(!b.getUser().getUsername().equals(username)){
            throw new RuntimeException("Unauthorized");
        }
        if(b.getReturned()) throw new RuntimeException("Book already returned");
        if(b.getDueDate().isBefore(LocalDate.now())){
            long daysLate = ChronoUnit.DAYS.between(b.getDueDate(), LocalDate.now());
            b.setFineAmount((int) daysLate * 10);
        }
        else{
            b.setFineAmount(0);
        }
        b.setReturned(true);
        Book bookEntity = b.getBook();
        bookEntity.setStock(bookEntity.getStock() + 1);
        bookRepository.save(bookEntity);
        b.setReturnDate(LocalDate.now());
        Borrow saved = borrowRepository.save(b);
        String message;
        if(saved.getFineAmount() > 0){
            message = "Pay fine of amount " + saved.getFineAmount();
        }else{
            message = "Book returned successfully";
        }
        return new BorrowResponse(saved.getId(), saved.getUser().getUsername(), saved.getBook().getName(), saved.getDueDate(), saved.getFineAmount(), message);
    }
}
