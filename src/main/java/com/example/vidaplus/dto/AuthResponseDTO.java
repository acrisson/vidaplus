package com.example.vidaplus.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
public class AuthResponseDTO {
    private Long id;
    private String username;
    private Set<String> roles;
    private String message;
    private boolean success;

    public AuthResponseDTO(Long id, String username, Set<String> roles, String message, boolean success) {
        this.id = id;
        this.username = username;
        this.roles = roles;
        this.message = message;
        this.success = success;
    }
}





