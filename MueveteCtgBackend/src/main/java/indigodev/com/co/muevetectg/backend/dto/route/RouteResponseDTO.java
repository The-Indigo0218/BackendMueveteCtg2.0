package indigodev.com.co.muevetectg.backend.dto.route;

public record RouteResponseDTO(
        String standardRouteData, // JSON de la ruta sin considerar nuestros reportes
        String smartRouteData,    // JSON de la ruta que SÍ considera nuestros reportes
        boolean offerIncentive,
        int rewardPoints
) {}