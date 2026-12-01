package com.monex.usuarios.service;

import com.monex.usuarios.dto.AtualizarRequest;
import com.monex.usuarios.dto.CadastroRequest;
import com.monex.usuarios.dto.UsuarioResponse;
import com.monex.usuarios.model.Usuario;
import com.monex.usuarios.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PutMapping;
import tools.jackson.databind.ser.jdk.UUIDSerializer;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository,PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional <Usuario> cadastrar(CadastroRequest cadastroRequest){

        if (usuarioRepository.existsByEmail(cadastroRequest.getEmail())){
            return Optional.empty();
        }

        Usuario usuario = new Usuario(
                cadastroRequest.getName(),
                cadastroRequest.getEmail(),
                passwordEncoder.encode(cadastroRequest.getPassword()),
                cadastroRequest.getAge()
        );
        Usuario usuarioFinal = usuarioRepository.save(usuario);
        return Optional.of(usuarioFinal);

    }

    public Optional <Usuario> autenticar (String email, String password){

    Optional <Usuario> usuario = usuarioRepository.findByEmail(email);
    if (usuario.isEmpty()){
        return Optional.empty();
    }
    Usuario usuarioFinal = usuario.get();

    if (!passwordEncoder.matches(password,usuarioFinal.getPassword())){
    return Optional.empty();
    }
    return Optional.of(usuarioFinal);

    }

    public Optional <Usuario> buscarId (Long id){
        Optional <Usuario> usuario = usuarioRepository.findById(id);
        if (usuario.isEmpty()){
            return Optional.empty();
        }
        Usuario usuarioFinal = usuario.get();
        return Optional.of(usuarioFinal);
        }

        public List <Usuario> buscarName (String name) {
        List <Usuario> usuarios = usuarioRepository.findByNameContainingIgnoreCase(name);
        return usuarios;
        }

        public boolean apagar (Long id){

       if (!usuarioRepository.existsById(id)){
           return false;
       }
       usuarioRepository.deleteById(id);
        return true;
        }

      public Optional <Usuario> atualizar (Long id, AtualizarRequest atualizarRequest){

        Optional <Usuario> usuarioInicial = usuarioRepository.findById(id);
        if (usuarioInicial.isEmpty()){
            return Optional.empty();
        }

        Usuario usuarioAtualiar = usuarioInicial.get();

        usuarioAtualiar.setEmail(atualizarRequest.getEmail());
        usuarioAtualiar.setPassword(passwordEncoder.encode(atualizarRequest.getPassword()));

        Usuario usuarioFinal = usuarioRepository.save(usuarioAtualiar);
        return Optional.of(usuarioFinal);
      }


      public boolean emailDisponivel (Long id , String email){

        Optional <Usuario> buscador = usuarioRepository.findByEmail(email);
        if (buscador.isEmpty()){
            return true;
        }
        Usuario achei = buscador.get();

        if (achei.getId().equals(id)){
        return true;
    }
        return false;
    }

}

    

