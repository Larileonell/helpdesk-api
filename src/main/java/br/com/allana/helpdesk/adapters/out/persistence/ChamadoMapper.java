package br.com.allana.helpdesk.adapters.out.persistence;


import br.com.allana.helpdesk.domain.Chamado;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ChamadoMapper {

    @Mapping(target = "versao", ignore = true)
    ChamadoJpaEntity toEntity(Chamado chamado);

    default Chamado toDomain(ChamadoJpaEntity entity) {
        return Chamado.reconstituir(
                entity.getId(), entity.getTitulo(), entity.getDescricao(),
                entity.getPrioridade(), entity.getSolicitanteId(),
                entity.getAbertoEm(), entity.getPrazoSla(), entity.getStatus(),
                entity.getResponsavelId(), entity.getResolvidoEm());
    }
}
