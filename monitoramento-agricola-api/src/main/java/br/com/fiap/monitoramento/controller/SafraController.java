package br.com.fiap.monitoramento.controller;

import br.com.fiap.monitoramento.model.dto.SafraDTO;
import br.com.fiap.monitoramento.service.SafraService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;
import org.springdoc.core.annotations.ParameterObject;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/safra")
public class SafraController {

    private final SafraService service;

    public SafraController(SafraService service) { this.service = service; }

    // Listar todos com paginação
    @GetMapping
    public Page<SafraDTO> listar(
            @ParameterObject
            @PageableDefault(size = 20, sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        return service.listarTodasPaginado(pageable);
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public SafraDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    // Criar nova Safra
    @PostMapping
    public SafraDTO salvar(@Valid @RequestBody SafraDTO dto) {
        return service.salvar(dto);
    }

    // Atualizar Safra existente
    @PutMapping("/{id}")
    public SafraDTO atualizar(@PathVariable Long id, @Valid @RequestBody SafraDTO dto) {
        return service.atualizar(id, dto);
    }

    // Deletar Safra
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.remover(id);
    }
}