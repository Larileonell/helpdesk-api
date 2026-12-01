package br.com.allana.helpdesk.domain;

import java.time.LocalDateTime;
import java.util.Objects;

public class Chamado {
    private Long id;                       // null até salvar no banco
    private final String titulo;
    private final String descricao;
    private final Prioridade prioridade;
    private final Long solicitanteId;
    private final LocalDateTime abertoEm;
    private final LocalDateTime prazoSla;

    private StatusChamado status;          // muda com o tempo
    private Long responsavelId;            // null até alguém assumir
    private LocalDateTime resolvidoEm;     // null até resolver

    private Chamado(Long id, String titulo, String descricao, Prioridade prioridade,
                    Long solicitanteId, LocalDateTime abertoEm, LocalDateTime prazoSla,
                    StatusChamado status, Long responsavelId, LocalDateTime resolvidoEm) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.solicitanteId = solicitanteId;
        this.abertoEm = abertoEm;
        this.prazoSla = prazoSla;
        this.status = status;
        this.responsavelId = responsavelId;
        this.resolvidoEm = resolvidoEm;
    }

    public static Chamado abrir(String titulo, String descricao, Prioridade prioridade,
                                Long solicitanteId, LocalDateTime agora) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("Título é obrigatório");
        }
        Objects.requireNonNull(prioridade, "Prioridade é obrigatória");
        Objects.requireNonNull(solicitanteId, "Solicitante é obrigatório");
        Objects.requireNonNull(agora, "Data de abertura é obrigatória");

        LocalDateTime prazo = agora.plus(prioridade.prazoSla());

        return new Chamado(null, titulo, descricao, prioridade, solicitanteId,
                agora, prazo, StatusChamado.ABERTO, null, null);
    }
    public static Chamado reconstituir(Long id, String titulo, String descricao, Prioridade prioridade,
                                       Long solicitanteId, LocalDateTime abertoEm, LocalDateTime prazoSla,
                                       StatusChamado status, Long responsavelId, LocalDateTime resolvidoEm) {
        return new Chamado(id, titulo, descricao, prioridade, solicitanteId,
                abertoEm, prazoSla, status, responsavelId, resolvidoEm);
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public Long getSolicitanteId() {
        return solicitanteId;
    }

    public LocalDateTime getAbertoEm() {
        return abertoEm;
    }

    public LocalDateTime getPrazoSla() {
        return prazoSla;
    }

    public StatusChamado getStatus() {
        return status;
    }

    public Long getResponsavelId() {
        return responsavelId;
    }

    public LocalDateTime getResolvidoEm() {
        return resolvidoEm;
    }
}
