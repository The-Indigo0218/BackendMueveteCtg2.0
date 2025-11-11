package indigodev.com.co.muevetectg.backend.config;

import indigodev.com.co.muevetectg.backend.model.report.CongestionReport;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class CongestionPoints {

    public static final List<ScheduledCongestion> PREDEFINED_CONGESTION_POINTS = List.of(
            // 1. Glorieta de la Ronda Real (Hora Pico Matutina)
            new ScheduledCongestion(
                    "VIRTUAL-001", "Congestión Crónica: Ronda Real", 10.404, -75.503,
                    "Alto flujo vehicular matutino", LocalTime.of(0, 0), LocalTime.of(23, 59)
            ),
            // 2. Mercado de Bazurto - Av. Pedro de Heredia (Día Entero)
            new ScheduledCongestion(
                    "VIRTUAL-002", "Congestión Crónica: Mercado de Bazurto", 10.418, -75.526,
                    "Alto flujo vehicular y comercial", LocalTime.of(8, 0), LocalTime.of(18, 0)
            ),
            // 3. Entrada a Bocagrande - Av. San Martín (Hora Pico Vespertina)
            new ScheduledCongestion(
                    "VIRTUAL-003", "Congestión Crónica: Entrada a Bocagrande", 10.420, -75.553,
                    "Alto flujo vehicular de tarde", LocalTime.of(17, 0), LocalTime.of(19, 0)
            ),
            // 4. Pie de la Popa (Hora Pico Vespertina)
            new ScheduledCongestion(
                    "VIRTUAL-004", "Congestión Crónica: Pie de la Popa", 10.425, -75.539,
                    "Congestión por salida laboral", LocalTime.of(17, 30), LocalTime.of(19, 0)
            ),
            // 5. Bomba El Amparo (Hora Pico Matutina y Vespertina)
            new ScheduledCongestion(
                    "VIRTUAL-005", "Congestión Crónica: Bomba El Amparo", 10.395, -75.488,
                    "Nudo de tráfico en horas pico", LocalTime.of(7, 0), LocalTime.of(9, 0)
            ),
            new ScheduledCongestion(
                    "VIRTUAL-006", "Congestión Crónica: Bomba El Amparo (Tarde)", 10.395, -75.488,
                    "Nudo de tráfico en horas pico", LocalTime.of(17, 0), LocalTime.of(19, 30)
            ),
            // 6. Corredor de Carga - Mamonal (Salida de Zona Industrial)
            new ScheduledCongestion(
                    "VIRTUAL-007", "Congestión Crónica: Salida de Mamonal", 10.345, -75.518,
                    "Salida de trabajadores de zona industrial", LocalTime.of(16, 30), LocalTime.of(18, 0)
            ),
            // 7. Centro Histórico - Cerca de la Torre del Reloj (Noche de Fin de Semana)
            new ScheduledCongestion(
                    "VIRTUAL-008", "Congestión Crónica: Noche en el Centro", 10.423, -75.549,
                    "Alto flujo turístico y de ocio nocturno",  LocalTime.of(19, 0), LocalTime.of(22, 0)
            )
    );

    // Clase de ayuda para definir un punto de congestión programado
    public record ScheduledCongestion(
            String id, String location, double latitude, double longitude,
            String issue,  LocalTime startTime, LocalTime endTime
    ) {
        public CongestionReport toReport() {
            return CongestionReport.builder()
                    .id(id)
                    .location(location)
                    .latitude(latitude)
                    .longitude(longitude)
                    .status("Activo")
                    .createdAt(LocalDateTime.now())
                    .issue(issue)
                    .impact("Alto")
                    .isVirtual(true)
                    .dattAgents(new ArrayList<>())
                    .build();
        }
    }
}
