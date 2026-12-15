package com.fiap.gerenciamento_usuario.repositories;

import com.fiap.gerenciamento_usuario.entities.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository< UsuarioEntity, Long> {



}
