package indigodev.com.co.muevetectg.backend.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Reward {
    private String id;
    private String partnerName;
    private String description;
    private int pointsCost;
    private String terms; // Conditions
}
