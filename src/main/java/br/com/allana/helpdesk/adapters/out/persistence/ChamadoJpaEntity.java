package br.com.allana.helpdesk.adapters.out.persistence;

import br.com.allana.helpdesk.domain.Prioridade;
import br.com.allana.helpdesk.domain.StatusChamado;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "chamado")
public class ChamadoJpaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String titulo;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descricao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private Prioridade prioridade;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private StatusChamado status;

    @Column(name = "solicitante_id", nullable = false)
    private Long solicitanteId;

    @Column(name = "responsavel_id")
    private Long responsavelId;

    @Column(name = "aberto_em", nullable = false)
    private LocalDateTime abertoEm;

    @Column(name = "prazo_sla", nullable = false)
    private LocalDateTime prazoSla;

    @Column(name = "resolvido_em")
    private LocalDateTime resolvidoEm;

    @Version
    @Column(nullable = false)
    private Long versao;

    protected ChamadoJpaEntity() {
    }
    public ChamadoJpaEntity(Long id, String titulo, String descricao, Prioridade prioridade,
                            StatusChamado status, Long solicitanteId, Long responsavelId,
                            LocalDateTime abertoEm, LocalDateTime prazoSla,
                            LocalDateTime resolvidoEm, Long versao) {
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.prioridade = prioridade;
        this.status = status;
        this.solicitanteId = solicitanteId;
        this.responsavelId = responsavelId;
        this.abertoEm = abertoEm;
        this.prazoSla = prazoSla;
        this.resolvidoEm = resolvidoEm;
        this.versao = versao;
    }
    public Long getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public Prioridade getPrioridade() { return prioridade; }
    public StatusChamado getStatus() { return status; }
    public Long getSolicitanteId() { return solicitanteId; }
    public Long getResponsavelId() { return responsavelId; }
    public LocalDateTime getAbertoEm() { return abertoEm; }
    public LocalDateTime getPrazoSla() { return prazoSla; }
    public LocalDateTime getResolvidoEm() { return resolvidoEm; }
    public Long getVersao() { return versao; }

}