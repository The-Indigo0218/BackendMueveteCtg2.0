package indigodev.com.co.muevetectg.backend.dto.ticket; // Or config.model

/**
 * Represents the static information associated with a specific traffic infraction code.
 */
public record InfractionDetails(
        String description,
        String category, // "Minor", "Serious", "Very Serious"
        double fixedFineAmount
) {}