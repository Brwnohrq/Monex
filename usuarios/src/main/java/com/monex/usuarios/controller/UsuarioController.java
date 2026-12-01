package com.monex.usuarios.controller;

import com.monex.usuarios.dto.AtualizarRequest;
import com.monex.usuarios.dto.CadastroRequest;
import com.monex.usuarios.dto.UsuarioResponse;
import com.monex.usuarios.model.Usuario;
import com.monex.usuarios.service.UsuarioService;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequestMapping ("/usuarios")
@RestController


public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping
    public ResponseEntity <?> cadastrar (@Valid @RequestBody CadastroRequest request){
        Optional <Usuario> usuario = usuarioService.cadastrar(request);
        if (usuario.isEmpty()){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("email ja em uso");
        }
        Usuario usuarioFinal = usuario.get();
        return ResponseEntity.status(HttpStatus.CREATED).body(new UsuarioResponse(usuarioFinal));
    }

    @GetMapping("/{id}")
    public ResponseEntity <?> buscarId (@PathVariable("id") Long id ){

        Optional <Usuario> usuarioInicial = usuarioService.buscarId(id);
        if (usuarioInicial.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Id invalido");
        }
        Usuario usuarioFinal = usuarioInicial.get();
        return ResponseEntity.ok(new UsuarioResponse(usuarioFinal));

    }

    @GetMapping("/nome/{name}")
    public ResponseEntity <?> buscarName (@PathVariable String name){

        List <Usuario> usuarios = usuarioService.buscarName(name);
        List <UsuarioResponse> respostas = new ArrayList<>();

        for (Usuario a : usuarios){
            respostas.add(new UsuarioResponse(a));
        }
        return ResponseEntity.ok(respostas);
    }

    @DeleteMapping("/id/{id}")
    public ResponseEntity <?> apagar (@PathVariable Long id){

        if (!usuarioService.apagar(id)){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("ID nao encontrado");
        }
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/id/{id}")
    public ResponseEntity <?> atualiar
            (@PathVariable Long id, @Valid @RequestBody AtualizarRequest request){

        if (!usuarioService.emailDisponivel(id, request.getEmail())){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Email ja em uso");
        }

        Optional <Usuario> usuario = usuarioService.atualizar(id, request);
        if (usuario.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Erro de atualizacao");
        }
        Usuario usuarioFinal = usuario.get();
        return ResponseEntity.ok(new UsuarioResponse(usuarioFinal));
    }


}