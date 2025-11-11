package indigodev.com.co.muevetectg.backend.dto.tomtom;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import indigodev.com.co.muevetectg.backend.dto.route.RouteDTO;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record TomTomResponseDTO(
        List<RouteDTO> routes
) {}
