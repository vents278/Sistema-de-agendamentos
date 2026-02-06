package com.VenturaTech.Sistema.de.agendamentos.infrastructure.repository;

import com.VenturaTech.Sistema.de.agendamentos.infrastructure.entity.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface AgendamentoRrepository extends JpaRepository<Agendamento, Long> {

    Agendamento findByServicoAndDataHoraAgendamentoBetween(String servico, LocalDateTime dataHoraInicio,LocalDateTime dataHoraFinal);

}
