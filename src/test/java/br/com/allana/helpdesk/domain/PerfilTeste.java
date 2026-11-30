package br.com.allana.helpdesk.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

class PerfilTeste {
     @Test
     void clienteNaoPodeAssumirChamado() {
         assertThat(Perfil.CLIENTE.podeAssumirChamado()).isFalse();
     }
}
