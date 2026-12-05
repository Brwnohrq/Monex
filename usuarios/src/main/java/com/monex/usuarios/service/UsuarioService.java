package com.monex.usuarios.service;

import com.monex.usuarios.dto.CadastroRequest;
import com.monex.usuarios.dto.LoginRequest;
import com.monex.usuarios.model.Usuario;
import com.monex.usuarios.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Optional<Usuario> cadastrar(CadastroRequest request) {

        Optional <Usuario> usuario = usuarioRepository.findByEmail(request.getEmail());
        if (usuario.isEmpty()){
            return Optional.empty();
        }
        Usuario usuarioFinal = usuario.get();
        usuarioRepository.save(usuarioFinal);
        return Optional.of(usuarioFinal);
    }

    public Optional <Usuario> autenticar (LoginRequest request, PasswordEncoder passwordEncoder){

        Optional <Usuario> usuario = usuarioRepository.findByEmail(request.getEmail());
        if (usuario.isEmpty()){
            return Optional.empty();
        }
        Usuario usuarioFinal = usuario.get();

        if (!passwordEncoder.matches(request.getPassword(), usuarioFinal.getPassword())) {
            return Optional.empty();
        }
        return Optional.of(usuarioFinal);
    }


}