package br.com.allana.helpdesk.domain;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class StatusChamadoTest {

    @Test
    void naoDevePermitirIrDeAbertoDiretoParaFechado() {
        boolean pode = StatusChamado.ABERTO.podeIrPara(StatusChamado.FECHADO);

        assertThat(pode).isFalse();
    }

    @Test
    void devePermitirFecharUmChamadoResolvido() {
        boolean pode = StatusChamado.RESOLVIDO.podeIrPara(StatusChamado.FECHADO);

        assertThat(pode).isTrue();
    }

    @Test
    void chamadoFechadoNaoDeveIrParaNenhumStatus() {
        assertThat(StatusChamado.FECHADO.proximosPermitidos()).isEmpty();
        assertThat(StatusChamado.FECHADO.isFinal()).isTrue();
    }
}
