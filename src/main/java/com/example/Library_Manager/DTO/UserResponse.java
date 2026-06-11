package com.example.Library_Manager.DTO;
import com.example.Library_Manager.Model.Role;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserResponse {
    private Long id;
    private String username;
    private Role role;
    private String errorMessage;
}
