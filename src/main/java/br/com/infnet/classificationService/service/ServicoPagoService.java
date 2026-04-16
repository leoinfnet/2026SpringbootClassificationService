package br.com.infnet.classificationService.service;

import br.com.infnet.classificationService.Auditoria;
import br.com.infnet.classificationService.MonitorarTempo;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;

@Service
public class ServicoPagoService {
    @MonitorarTempo@Auditoria
    public void invocaEndpointMuitoCaro(){
        LocalDateTime inicio = LocalDateTime.now();
        System.out.printf("Invocando metodo caro");
        System.out.println("Resgistrando chamada");
        LocalDateTime fim = LocalDateTime.now();
    }
    public void gravaInicio(){
        LocalDateTime inicio = LocalDateTime.now();

    }
}
