package br.com.allana.helpdesk.application.port.in;

import br.com.allana.helpdesk.domain.Prioridade;

public record AbrirChamadoCommand(
        String titulo,
        String descricao,
        Prioridade prioridade,
        Long solicitanteId
) {}