package br.com.allana.helpdesk.application.port.in;

import br.com.allana.helpdesk.domain.Chamado;

public interface AbrirChamadoUseCase {
    Chamado abrir(AbrirChamadoCommand command);
}
