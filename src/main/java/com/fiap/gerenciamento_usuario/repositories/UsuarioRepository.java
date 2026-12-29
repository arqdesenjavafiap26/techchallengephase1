package com.fiap.gerenciamento_usuario.repositories;

import com.fiap.gerenciamento_usuario.entities.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository< UsuarioEntity, Long> {

   Optional<UsuarioEntity> findByEmail(String email);

    @Transactional
    void deleteByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByLogin(String login);
    boolean existsByEmailAndIdNot(String email, Long id);
    boolean existsByLoginAndIdNot(String email, Long id); 


    // buscando usuario pelo login
    Optional<UsuarioEntity> findByLogin(String login);
    List<UsuarioEntity> findByNomeContainingIgnoreCase(String nome);

}
