package com.monex.usuarios.dto;


import jakarta.validation.constraints.*;

public class CadastroRequest {


    @NotBlank(message = "Digite um nome")
    @Pattern(regexp = "^\\p{L}+([ '-]\\p{L}+)*$", message = "Digite apenas o nome")
    @Size(min = 3, max = 72, message = "Digite um nome entre 3 a 72 caracteres")
    private String name;

    @Email(message = "Digite um email valido")
    @Size (min = 3, max = 72, message = "Digite um email entre 3 a 72 caracteres")
    @NotBlank (message = "Digite um email")
    private String email;

    @NotBlank (message = "Digite uma senha")
    @Size(min = 6, max = 72, message = "Digite uma senha entre 6 a 72 caracteres")
    private String password;

    @NotNull(message = "Digite uma idade")
    @Min(value = 18, message = "Idade minima 18 anos")
    @Max(value = 110, message = "Digite uma idade valida")
    private Integer age;

    public CadastroRequest(String name, String email, String password, Integer age) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.age = age;
    }

    protected CadastroRequest (){}

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Integer getAge() {
        return age;
    }
}