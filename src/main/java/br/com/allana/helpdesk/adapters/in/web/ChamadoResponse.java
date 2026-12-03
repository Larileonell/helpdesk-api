package br.com.allana.helpdesk.adapters.in.web;

import br.com.allana.helpdesk.domain.Chamado;
import br.com.allana.helpdesk.domain.Prioridade;
import br.com.allana.helpdesk.domain.StatusChamado;

import java.time.LocalDateTime;

public record ChamadoResponse(
        Long id,
        String titulo,
        Prioridade prioridade,
        StatusChamado status,
        LocalDateTime abertoEm,
        LocalDateTime prazoSla
) {
    public static ChamadoResponse from(Chamado chamado) {
        return new ChamadoResponse(chamado.getId(), chamado.getTitulo(),
                chamado.getPrioridade(), chamado.getStatus(),
                chamado.getAbertoEm(), chamado.getPrazoSla());
    }
}