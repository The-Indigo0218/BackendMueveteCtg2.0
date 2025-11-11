package indigodev.com.co.muevetectg.backend.service;
import com.fasterxml.jackson.databind.ObjectMapper;
import indigodev.com.co.muevetectg.backend.dto.route.RouteResponseDTO;
import indigodev.com.co.muevetectg.backend.dto.tomtom.TomTomResponseDTO;
import indigodev.com.co.muevetectg.backend.dto.tomtom.AvoidAreasDTO;
import indigodev.com.co.muevetectg.backend.dto.tomtom.GeoPointDTO;
import indigodev.com.co.muevetectg.backend.dto.tomtom.RectangleDTO;
import indigodev.com.co.muevetectg.backend.dto.tomtom.TomTomPostRequestBody;
import indigodev.com.co.muevetectg.backend.repository.InMemoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.client.RestTemplate;

import java.util.*;


@Service
public class RoutingService {
    private final String apiKey;
    private final RestTemplate restTemplate;
    private final InMemoryRepository repository;
    private final ObjectMapper objectMapper;
    private static final int FIXED_REWARD_POINTS = 15; // Recompensa fija por desvío



    public RoutingService(@Value("${tomtom.api.key}") String apiKey, InMemoryRepository repository, ObjectMapper objectMapper) {
        this.apiKey = apiKey;
        this.repository = repository;
        this.objectMapper = objectMapper;
        this.restTemplate = new RestTemplate();
    }

    public RouteResponseDTO getRoutes(String origin, String destination) {
        String url = String.format(
                "https://api.tomtom.com/routing/1/calculateRoute/%s:%s/json?routeType=fastest&traffic=true&travelMode=car&maxAlternatives=2&key=%s",
                origin, destination, this.apiKey
        );

        try {
            //Calculo de la Ruta A (Sin reportes)
            String standardRouteData = this.restTemplate.getForObject(url,  String.class);
            TomTomResponseDTO standardResponseObject = this.objectMapper.readValue(standardRouteData, TomTomResponseDTO.class);

            //Calculo de la Ruta B (Con reportes)
            TomTomPostRequestBody smartBody = buildAvoidAreasBody();
            String smartRouteData = this.restTemplate.postForObject(url, smartBody, String.class);
            TomTomResponseDTO smartResponseObject = this.objectMapper.readValue(smartRouteData, TomTomResponseDTO.class);



            boolean offerIncentive = false;
            int rewardPoints = 0;

            if (areRoutesValid(standardResponseObject) && areRoutesValid(smartResponseObject)) {
                // Comparamos la longitud de ambas rutas. Si son diferentes, significa que calculamos un desvío.
                int standardLength = standardResponseObject.routes().get(0).summary().lengthInMeters();
                int smartLength = smartResponseObject.routes().get(0).summary().lengthInMeters();

                if (standardLength != smartLength) {
                    offerIncentive = true;
                    rewardPoints = FIXED_REWARD_POINTS;
                    System.out.println("[GAMIFICACIÓN] ¡Ruta inteligente es diferente! Ofreciendo " + rewardPoints + " puntos por tomar el desvío cívico.");
                }
            }

            // Devolvemos AMBAS rutas al frontend.
            return new RouteResponseDTO(standardRouteData, smartRouteData, offerIncentive, rewardPoints);


        } catch (Exception e) {
            System.err.println("Error al procesar la respuesta de TomTom: " + e.getMessage());
            // En caso de error, devolvemos un objeto de error en ambos campos.
            String errorResponse = "{\"error\":\"No se pudo calcular la ruta.\"}";
            return new RouteResponseDTO(errorResponse, errorResponse, false, 0);
        }
    }

    private TomTomPostRequestBody buildAvoidAreasBody() {
        var activeReports = repository.findAllActiveReports();
        List<RectangleDTO> rectangleDTOList = new ArrayList<>();
        activeReports.stream()
                .filter(report -> "Alto".equalsIgnoreCase(report.getImpact()))
                .forEach(report -> {
                    double offset = 0.002; // ~220 metros
                    double north = report.getLatitude() + offset;
                    double south = report.getLatitude() - offset;
                    double east = report.getLongitude() + offset;
                    double west = report.getLongitude() - offset;
                   GeoPointDTO southWestCorner = new GeoPointDTO(south, west);
                   GeoPointDTO northEastCorner = new GeoPointDTO(north, east);
                   RectangleDTO rectangle = new RectangleDTO(southWestCorner, northEastCorner);
                    rectangleDTOList.add(rectangle);
                });

        AvoidAreasDTO avoidAreas = new AvoidAreasDTO(rectangleDTOList);
        /*TomTomPostRequestBody body = new TomTomPostRequestBody(avoidAreas);

        try {
            System.out.println("[DEBUG] 3. Cuerpo de la Petición POST a TomTom: " + objectMapper.writeValueAsString(body) + "\n");
        } catch (JsonProcessingException e) {
            System.err.println("Error al serializar el cuerpo de la peticion para depuración.");
        }*/

        return new TomTomPostRequestBody(avoidAreas);
    }

    private boolean areRoutesValid(TomTomResponseDTO response) {
        return response != null && response.routes() != null && !response.routes().isEmpty() && response.routes().get(0).summary() != null && response.routes().get(0).summary().lengthInMeters() != null;
    }
}

