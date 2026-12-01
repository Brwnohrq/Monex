package com.monex.usuarios.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class AtualizarRequest {

    @NotBlank(message = "Digite um email")
    @Email (message = "Digite um email valido")
    @Size (min = 3,max = 72,message = "Tamanho deve ser de 3 a 72")
    private String email;

    @NotBlank (message = "Digite uma senha")
    @Size (min = 6,max = 72,message = "Tamanho deve ser de 6 a 72")
    private String password;

    public AtualizarRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    protected AtualizarRequest (){}

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }
}
