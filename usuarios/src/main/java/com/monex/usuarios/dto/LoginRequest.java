package com.monex.usuarios.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginRequest {

    @Email (message = "Digite um email valido")
    @NotBlank(message = "Digite um email")
    @Size(min = 3, max = 72,message = "Email deve ter de 3 a 72 caracteres")
    private String email;

    @NotBlank(message = "Digite uma senha")
    @Size (min = 6, max = 72, message = "Senha deve conter de 6 a 72 caracteres")
    private String password;

    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    protected LoginRequest (){}

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}