package com.fiap.gerenciamento_usuario.repositories;

import com.fiap.gerenciamento_usuario.entities.EnderecoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnderecoRepository extends JpaRepository<Long, EnderecoEntity> {
}
