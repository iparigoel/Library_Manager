package com.example.Library_Manager.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Library_Manager.Model.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    void deleteByUsername(String username);
}
