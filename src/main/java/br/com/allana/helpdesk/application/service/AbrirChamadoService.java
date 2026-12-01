package br.com.allana.helpdesk.application.service;

import br.com.allana.helpdesk.application.port.in.AbrirChamadoCommand;
import br.com.allana.helpdesk.application.port.in.AbrirChamadoUseCase;
import br.com.allana.helpdesk.application.port.out.SalvarChamadoPort;
import br.com.allana.helpdesk.domain.Chamado;

import java.time.Clock;
import java.time.LocalDateTime;

public class AbrirChamadoService implements AbrirChamadoUseCase {

    private final SalvarChamadoPort salvarChamadoPort;
    private final Clock clock;

    public AbrirChamadoService(SalvarChamadoPort salvarChamadoPort, Clock clock) {
        this.salvarChamadoPort = salvarChamadoPort;
        this.clock = clock;
    }

    @Override
    public Chamado abrir(AbrirChamadoCommand command) {
        Chamado chamado = Chamado.abrir(command.titulo(), command.descricao(),
                command.prioridade(), command.solicitanteId(), LocalDateTime.now(clock));
        return salvarChamadoPort.salvar(chamado);
    }
}