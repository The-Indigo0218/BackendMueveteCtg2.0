package indigodev.com.co.muevetectg.backend.model;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    private String id;
    private String cedula;
    private String name;
    private String lastname;
    private int age;
    private String email;
    private String phone;
    private int points;
    @Builder.Default
    private List<TrafficTicket> tickets = new ArrayList<>();
    @Builder.Default
    private List<String> plates = new ArrayList<>();;
}
