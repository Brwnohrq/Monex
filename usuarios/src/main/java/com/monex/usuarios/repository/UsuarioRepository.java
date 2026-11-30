package com.monex.usuarios.repository;

import com.monex.usuarios.model.Usuario;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository <Usuario, Long> {

    //Buscador por Email
    boolean existsByEmail(String email);
    Optional <Usuario> findByEmail(String email);


    //Buscador por name
    boolean existsByName (String name);
    List <Usuario> findByNameContainingIgnoreCase (String name);



    }