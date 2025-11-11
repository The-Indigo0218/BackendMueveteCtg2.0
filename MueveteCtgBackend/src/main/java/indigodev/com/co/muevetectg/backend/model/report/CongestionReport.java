package indigodev.com.co.muevetectg.backend.model.report;
import indigodev.com.co.muevetectg.backend.model.DattAgent;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@EqualsAndHashCode(callSuper=true, onlyExplicitlyIncluded=true)
@Data
@SuperBuilder
public class CongestionReport extends BaseReport {
    private String issue;
    private String impact;
    private boolean isVirtual;
    @Singular
    private List<DattAgent> dattAgents;

}
