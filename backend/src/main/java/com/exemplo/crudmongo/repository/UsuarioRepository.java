package com.exemplo.crudmongo.repository;

import com.exemplo.crudmongo.Model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {


    Optional<Usuario> findByUsername(String username);

    // Buscar por nome contendo um texto (ex: parte do nome)
    java.util.List<Usuario> findByNomeContainingIgnoreCase(String nome);

    // Buscar pessoas com idade exata
    List<Usuario> findByIdade(Integer idade);

    // Paginação automática
    Page<Usuario> findAll(Pageable pageable);
}
