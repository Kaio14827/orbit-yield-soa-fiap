package br.com.fiap.monitoramento.repository;
import br.com.fiap.monitoramento.model.entity.MonitoramentoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface MonitoramentoRepository extends JpaRepository<MonitoramentoEntity, Long> {}