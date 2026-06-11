package com.example.Library_Manager.Controller;

import com.example.Library_Manager.DTO.LoginRequest;
import com.example.Library_Manager.DTO.RegisterRequest;
import com.example.Library_Manager.DTO.UpdateUser;
import com.example.Library_Manager.DTO.UserResponse;
import com.example.Library_Manager.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class UserController {

    public final UserService userService;
    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@RequestBody RegisterRequest user){
            return ResponseEntity.ok(userService.register(user));
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(@RequestBody LoginRequest request){
            return ResponseEntity.ok(userService.login(request));
    }

    @PostMapping("/admin/librarians")
    public ResponseEntity<UserResponse> registerLibrarian(@RequestBody RegisterRequest user){
            return ResponseEntity.ok(userService.registerLibrarian(user));
    }

    @PostMapping("/admin/admins")
    public ResponseEntity<UserResponse> registerNewAdmin(@RequestBody RegisterRequest user){
            return ResponseEntity.ok(userService.registerNewAdmin(user));
    }

    @DeleteMapping("/admin/users/{username}")
    public ResponseEntity<UserResponse> delete(@PathVariable("username") String username){
            return ResponseEntity.ok(userService.deleteUser(username));
    }

    @PutMapping("/admin/users/{username}")
    public ResponseEntity<UserResponse> update(@PathVariable("username") String username, @RequestBody UpdateUser newUser){
            return ResponseEntity.ok(userService.updateUser(username, newUser));
    }
}
