package indigodev.com.co.muevetectg.backend.model;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Builder
public class DattAgent {
    private String id;
    private String cedula;
    private String name;
    private String lastname;
    private boolean inService;
}
