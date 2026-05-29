package br.com.fiap.monitoramento.controller;

import br.com.fiap.monitoramento.model.dto.MonitoramentoDTO;
import br.com.fiap.monitoramento.service.MonitoramentoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/monitoramento")
public class MonitoramentoController {

    private final MonitoramentoService service;

    public MonitoramentoController(MonitoramentoService service) {
        this.service = service;
    }

    // Listar todos
    @GetMapping
    public List<MonitoramentoDTO> listar() {
        return service.listarAlertas();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<MonitoramentoDTO> buscarPorId(@PathVariable Long id) {
        MonitoramentoDTO dto = service.buscarPorId(id);
        return dto != null ? ResponseEntity.ok(dto) : ResponseEntity.notFound().build();
    }

    // Criar novo registro
    @PostMapping
    public ResponseEntity<String> criar(@RequestBody MonitoramentoDTO dto) {
        service.salvar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Registro criado com sucesso.");
    }

    // Atualizar registro existente
    @PutMapping("/{id}")
    public ResponseEntity<String> atualizar(@PathVariable Long id, @RequestBody MonitoramentoDTO dto) {
        service.atualizar(id, dto);
        return ResponseEntity.ok("Registro atualizado com sucesso.");
    }

    // Deletar registro
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletar(@PathVariable Long id) {
        service.remover(id);
        return ResponseEntity.ok("Registro " + id + " deletado com sucesso.");
    }
}