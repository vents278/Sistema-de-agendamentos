package com.VenturaTech.Sistema.de.agendamentos.service;


import com.VenturaTech.Sistema.de.agendamentos.infrastructure.entity.Agendamento;
import com.VenturaTech.Sistema.de.agendamentos.infrastructure.repository.AgendamentoRrepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

           private final AgendamentoRrepository agendamentoRrepository;

          public Agendamento salvarAgendamento (Agendamento agendamento) {

              LocalDateTime horaAgendamento = agendamento.getDataHoraAgendamento();
              LocalDateTime horaFim = agendamento.getDataHoraAgendamento().plusHours(1);
             Agendamento agendados = agendamentoRrepository.findByServicoAndDataHoraAgendamentoBetween
                      (agendamento.getServico(),horaAgendamento,horaFim);

              if (Objects.nonNull(agendados)){
                  throw new RuntimeException("Horario não disponivel");
              }

              return agendamentoRrepository.save(agendamento);


          }
}

