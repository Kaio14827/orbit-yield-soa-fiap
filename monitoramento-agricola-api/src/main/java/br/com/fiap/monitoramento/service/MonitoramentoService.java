package br.com.fiap.monitoramento.service;

import br.com.fiap.monitoramento.model.entity.MonitoramentoEntity;
import br.com.fiap.monitoramento.model.dto.MonitoramentoDTO;
import br.com.fiap.monitoramento.repository.MonitoramentoRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MonitoramentoService {

    private final MonitoramentoRepository repository;

    public MonitoramentoService(MonitoramentoRepository repository) {
        this.repository = repository;
    }

    public List<MonitoramentoDTO> listarAlertas() {
        return repository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public MonitoramentoDTO buscarPorId(Long id) {
        return repository.findById(id).map(this::toDTO).orElse(null);
    }

    public void salvar(MonitoramentoDTO dto) {
        repository.save(toEntity(dto));
    }

    public void atualizar(Long id, MonitoramentoDTO dto) {
        if (repository.existsById(id)) {
            MonitoramentoEntity entity = toEntity(dto);
            entity.setId(id);
            repository.save(entity);
        }
    }

    public void remover(Long id) { repository.deleteById(id); }

    // Conversão Entity
    private MonitoramentoDTO toDTO(MonitoramentoEntity m) {
        return new MonitoramentoDTO(
                m.getTimestamp().toString(),
                m.getMoisture(),
                "Status Normal"
        );
    }

    private MonitoramentoEntity toEntity(MonitoramentoDTO dto) {
        MonitoramentoEntity entity = new MonitoramentoEntity();

        entity.setTimestamp(LocalDateTime.parse(dto.getDataHora()));
        entity.setMoisture(dto.getUmidade());

        return entity;
    }
}