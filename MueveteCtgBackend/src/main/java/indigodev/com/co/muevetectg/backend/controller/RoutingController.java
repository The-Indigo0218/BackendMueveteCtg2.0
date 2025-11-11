package indigodev.com.co.muevetectg.backend.controller;

import indigodev.com.co.muevetectg.backend.dto.route.RouteRequestDTO;
import indigodev.com.co.muevetectg.backend.dto.route.RouteResponseDTO;
import indigodev.com.co.muevetectg.backend.service.RoutingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class RoutingController {


    final private RoutingService routingService;

    @Autowired
    public RoutingController(RoutingService routingService) {
        this.routingService = routingService;
    }


    @PostMapping("/api/routes")
    public RouteResponseDTO findRoutes(@RequestBody RouteRequestDTO request) {
        // El controlador recibe la petición y delega todo el trabajo pesado al servicio.
        return routingService.getRoutes(request.origin(), request.destination());
    }
}
