package indigodev.com.co.muevetectg.backend.config;

import indigodev.com.co.muevetectg.backend.dto.ticket.InfractionDetails;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Configuration class that holds the official catalog of traffic infractions.
 * It provides a Map where the key is the infraction code (e.g., "A1", "C02")
 * and the value contains the details (description, category, fine amount).
 */
@Configuration
public class InfractionCatalogConfig {

    // Using constants for categories improves maintainability
    private static final String MINOR = "Minor";
    private static final String SERIOUS = "Serious";
    private static final String VERY_SERIOUS = "Very Serious"; // If applicable

    @Bean // @Bean tells Spring to manage this Map as a Singleton Bean
    public Map<String, InfractionDetails> infractionCatalog() {
        Map<String, InfractionDetails> catalog = new HashMap<>();

        // --- Populate the Catalog  ---
        catalog.put("A1", new InfractionDetails("No transitar por la derecha de la vía", MINOR, 161035));
        catalog.put("A2", new InfractionDetails("Sujetarse de otro vehículo en circulación", MINOR, 161035));
        catalog.put("A3", new InfractionDetails("Transportar personas o cosas que disminuyan la visibilidad", MINOR, 161035));
        catalog.put("A4", new InfractionDetails("Transitar por andenes, aceras, puentes...", MINOR, 161035));

        catalog.put("B1", new InfractionDetails("Conducir un vehículo sin llevar consigo la licencia de conducción", SERIOUS, 322070));
        catalog.put("B2", new InfractionDetails("Conducir un vehículo con la licencia de conducción vencida", SERIOUS, 322070));
        catalog.put("B3", new InfractionDetails("Conducir un vehículo sin placas, o sin el permiso vigente.", SERIOUS, 322070));

        catalog.put("C1", new InfractionDetails ("Estacionar un vehículo en sitios prohibidos.", VERY_SERIOUS, 604100));
        catalog.put("C2", new InfractionDetails ("Transitar por sitios restringidos o en horas prohibidas", VERY_SERIOUS, 604100));
        catalog.put("C3", new InfractionDetails ("No portar llanta de repuesto.", VERY_SERIOUS, 604100));

        // Make the map unmodifiable after creation for safety
        return Collections.unmodifiableMap(catalog);
    }
}