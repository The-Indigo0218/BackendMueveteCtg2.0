package indigodev.com.co.muevetectg.backend.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class PointTransaction {
    @Builder.Default
    private String id = java.util.UUID.randomUUID().toString();
    private String userId;
    private int pointsAmount;
    private String reason;
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
}
