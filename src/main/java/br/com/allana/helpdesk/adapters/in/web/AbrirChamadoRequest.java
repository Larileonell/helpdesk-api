package br.com.allana.helpdesk.adapters.in.web;

import br.com.allana.helpdesk.domain.Prioridade;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record AbrirChamadoRequest(
        @NotBlank @Size(max = 150) String titulo,
        @Size(max = 5000) String descricao,
        @NotNull Prioridade prioridade,
        @NotNull Long solicitanteId
) {}