package indigodev.com.co.muevetectg.backend.model.report;

import indigodev.com.co.muevetectg.backend.model.Evidence;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@SuperBuilder
@EqualsAndHashCode(callSuper=true, onlyExplicitlyIncluded=true)
@Data
public class ParkingInfractionReport extends BaseReport {
    String plate;
    String creatorUserId;
    String infractionCode;
    @Singular("evidence")
    List<Evidence> evidenceLog;
}
