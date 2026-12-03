package br.com.allana.helpdesk.config;
import br.com.allana.helpdesk.application.port.in.AbrirChamadoUseCase;
import br.com.allana.helpdesk.application.port.out.SalvarChamadoPort;
import br.com.allana.helpdesk.application.service.AbrirChamadoService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;
import java.time.ZoneId;


@Configuration
public class BeanConfig {

    @Bean
    Clock clock() {
        return Clock.system(ZoneId.of("America/Recife"));
    }

    @Bean
    AbrirChamadoUseCase abrirChamadoUseCase(SalvarChamadoPort salvarChamadoPort, Clock clock) {
        return new AbrirChamadoService(salvarChamadoPort, clock);
    }
}
