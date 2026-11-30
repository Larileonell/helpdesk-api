package br.com.allana.helpdesk.domain;

public enum Perfil {
    CLIENTE,
    ATENDENTE,
    ADMIN;

    public boolean podeAssumirChamado() {
        return this == ATENDENTE || this == ADMIN;
    }
}
