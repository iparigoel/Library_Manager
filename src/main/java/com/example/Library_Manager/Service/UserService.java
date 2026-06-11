package com.example.Library_Manager.Service;

import com.example.Library_Manager.DTO.LoginRequest;
import com.example.Library_Manager.DTO.RegisterRequest;
import com.example.Library_Manager.DTO.UpdateUser;
import com.example.Library_Manager.DTO.UserResponse;
import com.example.Library_Manager.Model.Role;
import com.example.Library_Manager.Model.User;
import com.example.Library_Manager.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private PasswordEncoder passwordEncoder;
    public final UserRepository userRepository;
    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public UserResponse register(RegisterRequest user){
        if(user.getUsername() == null || user.getUsername().isBlank()){
            throw new RuntimeException("Username can not be empty");
        }
        if(user.getPassword() == null || user.getPassword().isBlank()){
            throw new RuntimeException("Password is necessary field");
        }
        User u = new User();
        u.setUsername(user.getUsername());
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        u.setPassword(encodedPassword);
        u.setRole(Role.STUDENT);
        User savedUser = userRepository.save(u);
        return new UserResponse(
                savedUser.getId(), savedUser.getUsername(), savedUser.getRole(), "New User Registered");
    }

    public UserResponse login(LoginRequest request){
        Optional<User> user = userRepository.findByUsername(request.getUsername());
        if(user.isEmpty()) throw new RuntimeException("Username not found");
        User u = user.get();
        boolean isMatch = passwordEncoder.matches(request.getPassword(), u.getPassword());
        if(!isMatch) throw new RuntimeException("Password is Invalid");
        return new UserResponse(
                u.getId(), u.getUsername(), u.getRole(), "Login Successful");
    }

    public UserResponse registerLibrarian(RegisterRequest user){
        if(user.getUsername() == null || user.getUsername().isBlank()){
            throw new RuntimeException("Username can not be empty");
        }
        if(user.getPassword() == null || user.getPassword().isBlank()){
            throw new RuntimeException("Password is necessary field");
        }
        if(userRepository.findByUsername(user.getUsername()).isPresent()){
            throw new RuntimeException("Username already exists");
        }
        User u = new User();
        u.setUsername(user.getUsername());
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        u.setPassword(encodedPassword);
        u.setRole(Role.LIBRARIAN);
        User savedUser = userRepository.save(u);
        return new UserResponse(
                savedUser.getId(), savedUser.getUsername(), savedUser.getRole(), "Librarian created successfully");
    }

    public UserResponse registerNewAdmin(RegisterRequest user){
        if(user.getUsername() == null || user.getUsername().isBlank()){
            throw new RuntimeException("Username can not be empty");
        }
        if(user.getPassword() == null || user.getPassword().isBlank()){
            throw new RuntimeException("Password is necessary field");
        }
        if(userRepository.findByUsername(user.getUsername()).isPresent()){
            throw new RuntimeException("Username already exists");
        }
        User u = new User();
        u.setUsername(user.getUsername());
        String encodedPassword = passwordEncoder.encode(user.getPassword());
        u.setPassword(encodedPassword);
        u.setRole(Role.ADMIN);
        User savedUser = userRepository.save(u);
        return new UserResponse(
                savedUser.getId(), savedUser.getUsername(), savedUser.getRole(), "New Admin created successfully");
    }

    public UserResponse deleteUser(String username){
        Optional<User> user = userRepository.findByUsername(username);
        if(user.isEmpty()) throw new RuntimeException("Username not found");
        userRepository.deleteByUsername(username);
        return new UserResponse(
                null, "",  null, "User deleted successfully");
    }

    public UserResponse updateUser(String username, UpdateUser newUser){
        Optional<User> user = userRepository.findByUsername(username);
        if(user.isEmpty()) throw new RuntimeException("Username not found");
        User u = user.get();
        if(newUser.getUsername() != null && !newUser.getUsername().isBlank()){
            u.setUsername(newUser.getUsername());
        }
        if(newUser.getPassword() != null && !newUser.getPassword().isBlank()){
            u.setPassword(passwordEncoder.encode(newUser.getPassword()));
        }
        User savedUser = userRepository.save(u);
        return new UserResponse(
                savedUser.getId(), savedUser.getUsername(), savedUser.getRole(), "User updated successfully");
    }
}
