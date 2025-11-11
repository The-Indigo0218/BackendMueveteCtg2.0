package indigodev.com.co.muevetectg.backend.dto.route;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RouteDTO(
        @JsonProperty("summary")
        RouteSummaryDTO summary
) {}