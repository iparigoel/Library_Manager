package com.example.Library_Manager.Repository;

import com.example.Library_Manager.Model.Book;
import com.example.Library_Manager.Model.Borrow;
import com.example.Library_Manager.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowRepository extends JpaRepository<Borrow, Long> {
    Boolean existsByUserAndBookAndReturnedFalse(User u, Book b);
}
