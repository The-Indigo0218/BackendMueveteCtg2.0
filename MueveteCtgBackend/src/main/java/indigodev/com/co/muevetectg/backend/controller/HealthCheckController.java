package indigodev.com.co.muevetectg.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HealthCheckController {
    @GetMapping("/health")
    public String checkHealth() {
        return "Estamos Ready Para mamar cafe y sacar esto adelante MUEVETE CARTAGENA!!!!!!!!!!!!!!";
    }
}
