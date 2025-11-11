package indigodev.com.co.muevetectg.backend.scheduler;

import indigodev.com.co.muevetectg.backend.config.CongestionPoints;
import indigodev.com.co.muevetectg.backend.repository.InMemoryRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;

@Component
public class CongestionScheduler {

    private final InMemoryRepository repository;

    public CongestionScheduler(InMemoryRepository repository) {
        this.repository = repository;
    }

    // Esta tarea se ejecuta cada minuto, todos los días.
    @Scheduled(cron = "0 * * * * ?")
    public void manageVirtualReports() {
        // Usamos la hora de Colombia
        LocalDateTime now = LocalDateTime.now(ZoneId.of("America/Bogota"));
        LocalTime currentTime = now.toLocalTime();
        DayOfWeek currentDay = now.getDayOfWeek();

        for (CongestionPoints.ScheduledCongestion point : CongestionPoints.PREDEFINED_CONGESTION_POINTS) {
            boolean isActiveWindow = currentTime.isAfter(point.startTime()) && currentTime.isBefore(point.endTime());

            // Regla especial para el Centro Histórico (solo noches de Jueves a Sábado)
            if (point.id().equals("VIRTUAL-008")) {
                boolean isWeekendNight = (currentDay == DayOfWeek.THURSDAY || currentDay == DayOfWeek.FRIDAY || currentDay == DayOfWeek.SATURDAY);
                if (!isWeekendNight) {
                    isActiveWindow = false;
                }
            }

            if (isActiveWindow) {
                // Si estamos en la ventana de tiempo, nos aseguramos de que el reporte exista
                if (repository.findReportById(point.id()).isEmpty()) {
                    System.out.println("[SCHEDULER] Activando reporte virtual: " + point.location());
                    repository.saveReport(point.toReport());
                }
            } else {
                // Si no estamos en la ventana de tiempo, nos aseguramos de que el reporte se elimine
                if (repository.findReportById(point.id()).isPresent()) {
                    System.out.println("[SCHEDULER] Desactivando reporte virtual: " + point.location());
                    repository.deleteReportById(point.id());
                }
            }
        }
    }
}

