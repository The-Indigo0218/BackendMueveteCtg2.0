package indigodev.com.co.muevetectg.backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class Evidence {
    private String id;
    private String photoUrl;
    private String submitByUserId;
    private LocalDateTime timestamp;
}
