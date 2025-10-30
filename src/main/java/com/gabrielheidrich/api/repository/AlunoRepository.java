package com.gabrielheidrich.api.repository;

import com.gabrielheidrich.api.entity.AlunoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AlunoRepository extends JpaRepository<AlunoEntity, Long> {
    List<AlunoEntity> findByNomeContainingIgnoreCase(String nome);
}
