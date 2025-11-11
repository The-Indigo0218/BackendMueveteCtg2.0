package indigodev.com.co.muevetectg.backend.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class Notification {
    @Builder.Default
    private String id = UUID.randomUUID().toString();
    private String userId;
    private String message;
    @Builder.Default
    private boolean isRead = false;
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();
}
