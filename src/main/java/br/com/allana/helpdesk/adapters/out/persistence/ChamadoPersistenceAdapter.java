package br.com.allana.helpdesk.adapters.out.persistence;

import br.com.allana.helpdesk.application.port.out.SalvarChamadoPort;
import br.com.allana.helpdesk.domain.Chamado;
import org.springframework.stereotype.Component;

@Component
public class ChamadoPersistenceAdapter implements SalvarChamadoPort {

    private final ChamadoJpaRepository repository;
    private final ChamadoMapper mapper;

    public ChamadoPersistenceAdapter(ChamadoJpaRepository repository, ChamadoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Chamado salvar(Chamado chamado) {
        ChamadoJpaEntity entity = mapper.toEntity(chamado);
        ChamadoJpaEntity salva = repository.save(entity);
        return mapper.toDomain(salva);
    }
}
