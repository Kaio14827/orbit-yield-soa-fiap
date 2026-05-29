package br.com.fiap.monitoramento.service;

import br.com.fiap.monitoramento.model.dto.SafraDTO;
import br.com.fiap.monitoramento.model.entity.SafraEntity;
import br.com.fiap.monitoramento.repository.SafraRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SafraService {

    private final SafraRepository repository;

    public SafraService(SafraRepository repository) { this.repository = repository; }

    // Listar todos paginado
    public Page<SafraDTO> listarTodasPaginado(Pageable pageable) {
        return repository.findAll(pageable).map(this::toDTO);
    }

    // Buscar por ID
    public SafraDTO buscarPorId(Long id) {
        SafraEntity entity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Safra não encontrada com id: " + id));
        return toDTO(entity);
    }

    // Salvar
    @Transactional
    public SafraDTO salvar(SafraDTO dto) {
        SafraEntity entity = new SafraEntity();
        copyDtoToEntity(dto, entity);
        return toDTO(repository.save(entity));
    }

    // Atualizar
    @Transactional
    public SafraDTO atualizar(Long id, SafraDTO dto) {
        SafraEntity entity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Safra não encontrada com id: " + id));
        copyDtoToEntity(dto, entity);
        return toDTO(repository.save(entity));
    }

    // Deletar
    @Transactional
    public void remover(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Safra não encontrada para deletar com id: " + id);
        }
        repository.deleteById(id);
    }

    private SafraDTO toDTO(SafraEntity entity) {
        return new SafraDTO(entity.getArea(), entity.getItem(), entity.getAno(),
                entity.getYield(), entity.getPesticides(), entity.getAvgTemp());
    }

    private void copyDtoToEntity(SafraDTO dto, SafraEntity entity) {
        entity.setArea(dto.getArea());
        entity.setItem(dto.getItem());
        entity.setAno(dto.getAno());
        entity.setYield(dto.getYield());
        entity.setPesticides(dto.getPesticides());
        entity.setAvgTemp(dto.getAvgTemp());
    }
}