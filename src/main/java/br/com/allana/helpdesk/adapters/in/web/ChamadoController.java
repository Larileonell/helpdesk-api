package br.com.allana.helpdesk.adapters.in.web;

import br.com.allana.helpdesk.application.port.in.AbrirChamadoCommand;
import br.com.allana.helpdesk.application.port.in.AbrirChamadoUseCase;
import br.com.allana.helpdesk.domain.Chamado;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping("/api/chamados")
public class ChamadoController {

    private final AbrirChamadoUseCase abrirChamadoUseCase;

    public ChamadoController(AbrirChamadoUseCase abrirChamadoUseCase) {
        this.abrirChamadoUseCase = abrirChamadoUseCase;
    }

    @PostMapping
    public ResponseEntity<ChamadoResponse> abrir(@Valid @RequestBody AbrirChamadoRequest request) {
        var command = new AbrirChamadoCommand(request.titulo(), request.descricao(),
                request.prioridade(), request.solicitanteId());

        Chamado chamado = abrirChamadoUseCase.abrir(command);

        return ResponseEntity
                .created(URI.create("/api/chamados/" + chamado.getId()))
                .body(ChamadoResponse.from(chamado));
    }
}