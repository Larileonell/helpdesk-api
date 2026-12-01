package br.com.allana.helpdesk.application.port.out;

import br.com.allana.helpdesk.domain.Chamado;

public interface SalvarChamadoPort {
    Chamado salvar(Chamado chamado);
}