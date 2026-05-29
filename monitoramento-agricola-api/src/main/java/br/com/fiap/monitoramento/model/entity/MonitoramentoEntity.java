package br.com.fiap.monitoramento.model.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tb_monitoramento_solo")
@Getter @Setter @NoArgsConstructor
public class MonitoramentoEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime timestamp;
    private Double moisture;
    private Double temperature;
    private Double ec;
    private Double ph;
    private Double nitrogenio;
    private Double fosforo;
    private Double potassio;
}