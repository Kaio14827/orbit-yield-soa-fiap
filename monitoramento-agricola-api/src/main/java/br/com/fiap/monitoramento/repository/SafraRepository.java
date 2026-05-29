package br.com.fiap.monitoramento.repository;

import br.com.fiap.monitoramento.model.entity.SafraEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SafraRepository extends JpaRepository<SafraEntity, Long> {
}