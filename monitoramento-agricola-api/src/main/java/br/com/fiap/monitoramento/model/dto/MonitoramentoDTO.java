package br.com.fiap.monitoramento.model.dto;
import lombok.*;

@Data @Builder @AllArgsConstructor @NoArgsConstructor
public class MonitoramentoDTO {
    private String dataHora;
    private Double umidade;
    private String status;
}