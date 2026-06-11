package com.example.Library_Manager.Repository;

import com.example.Library_Manager.Model.Book;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByName(String name);
    @Transactional
    void deleteByName(String name);
}
