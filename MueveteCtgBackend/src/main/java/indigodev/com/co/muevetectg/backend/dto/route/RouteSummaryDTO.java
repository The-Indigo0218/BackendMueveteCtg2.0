package indigodev.com.co.muevetectg.backend.dto.route;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RouteSummaryDTO(
        Integer travelTimeInSeconds,
        Integer historicTrafficTravelTimeInSeconds,
       Integer lengthInMeters
) {}
