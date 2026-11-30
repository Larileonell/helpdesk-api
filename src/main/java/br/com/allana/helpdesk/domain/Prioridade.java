package br.com.allana.helpdesk.domain;

import java.time.Duration;

public enum Prioridade {

    CRITICA(Duration.ofHours(4)),
    ALTA(Duration.ofHours(8)),
    MEDIA(Duration.ofHours(24)),
    BAIXA(Duration.ofHours(72));

    private final Duration prazoSla;

    Prioridade(Duration prazoSla) {
        this.prazoSla = prazoSla;
    }

    public Duration prazoSla() {
        return prazoSla;
    }
}

