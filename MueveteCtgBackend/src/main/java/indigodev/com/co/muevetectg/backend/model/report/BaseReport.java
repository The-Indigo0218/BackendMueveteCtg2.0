package indigodev.com.co.muevetectg.backend.model.report;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@SuperBuilder
public abstract class BaseReport {
    @EqualsAndHashCode.Include
    private String  id;
    private String  location;
    private double  latitude;
    private double  longitude;
    private String  status;
    private LocalDateTime createdAt;
}
