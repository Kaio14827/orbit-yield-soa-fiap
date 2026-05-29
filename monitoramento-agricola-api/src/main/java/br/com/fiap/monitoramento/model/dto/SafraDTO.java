package br.com.fiap.monitoramento.model.dto;

import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SafraDTO {
    private String area;
    private String item;
    private Integer ano;
    private Double yield;
    private Double pesticides;
    private Double avgTemp;
}