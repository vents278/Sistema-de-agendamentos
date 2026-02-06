package com.VenturaTech.Sistema.de.agendamentos.infrastructure.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name="agendamento")



public class Agendamento {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private String produto;
    private LocalDateTime dataHoraAgendamento;
    private String cliente;
    private LocalDateTime dataInsercao= LocalDateTime.now();
    private String servico;


}
