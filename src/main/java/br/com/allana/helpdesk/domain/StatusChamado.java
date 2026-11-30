package br.com.allana.helpdesk.domain;

import java.util.EnumSet;
import java.util.Set;

public enum StatusChamado {
        ABERTO,
        EM_ATENDIMENTO,
        AGUARDANDO_CLIENTE,
        RESOLVIDO,
        FECHADO;


        public Set<StatusChamado> proximosPermitidos (){
            return switch (this){
                case ABERTO -> EnumSet.of(EM_ATENDIMENTO);
                case EM_ATENDIMENTO -> EnumSet.of(AGUARDANDO_CLIENTE, RESOLVIDO);
                case AGUARDANDO_CLIENTE -> EnumSet.of(EM_ATENDIMENTO);
                case RESOLVIDO -> EnumSet.of(FECHADO, EM_ATENDIMENTO);
                case FECHADO -> EnumSet.noneOf(StatusChamado.class);
            };
        }
    public boolean podeIrPara(StatusChamado destino) {
        return proximosPermitidos().contains(destino);
    }

    public boolean isFinal() {
        return this == FECHADO;
    }
}
