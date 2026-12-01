package br.com.allana.helpdesk.domain;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ChamadoTest {

private static final LocalDateTime SEGUNDA_22H = LocalDateTime.of(2026, 12, 7, 22, 0);

@Test
void abrirDeveNascerAbertoComPrazoCalculado() {
    Chamado chamado = Chamado.abrir("VPN caiu", "Sem acesso", Prioridade.ALTA, 1L, SEGUNDA_22H);

    assertEquals(StatusChamado.ABERTO, chamado.getStatus());
    assertEquals(SEGUNDA_22H, chamado.getAbertoEm());
    assertEquals(LocalDateTime.of(2026, 12, 8, 6, 0), chamado.getPrazoSla());
    assertNull(chamado.getId());
    assertNull(chamado.getResponsavelId());
}
    @Test
    void abrirSemTituloDeveLancarExcecao() {
        IllegalArgumentException erro = assertThrows(IllegalArgumentException.class,
                () -> Chamado.abrir("  ", "Sem acesso", Prioridade.ALTA, 1L, SEGUNDA_22H));

        assertEquals("Título é obrigatório", erro.getMessage());
    }
}
