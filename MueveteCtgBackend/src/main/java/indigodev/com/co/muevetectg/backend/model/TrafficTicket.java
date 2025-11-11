package indigodev.com.co.muevetectg.backend.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class TrafficTicket {
    private String id;
    private String infractionCode; // e.g., "C02"
    private String description;
    private LocalDateTime date;
    private double fineAmount; // in COP
    private String status; // "Pending", "Paid", "In Civics Course", "Forgiven"
    private String category; // "Minor", "Serious", "Very Serious"
    private String assignedByAgentId;
    private String agentInfractionDescription;
    private String userId;
    private String plate;
}
