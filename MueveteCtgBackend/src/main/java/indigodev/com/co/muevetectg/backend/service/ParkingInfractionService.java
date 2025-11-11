package indigodev.com.co.muevetectg.backend.service;

import indigodev.com.co.muevetectg.backend.dto.report.CreateEvidenceDTO;
import indigodev.com.co.muevetectg.backend.dto.report.CreateParkingReportDTO;
import indigodev.com.co.muevetectg.backend.exception.ResourceNotFoundException;
import indigodev.com.co.muevetectg.backend.model.Evidence;
import indigodev.com.co.muevetectg.backend.model.User;
import indigodev.com.co.muevetectg.backend.model.report.ParkingInfractionReport;
import indigodev.com.co.muevetectg.backend.repository.InMemoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ParkingInfractionService {
    private final InMemoryRepository repository;
    private final UserService userService;
    private static final long EVIDENCE_WINDOW_MINUTES = 20;

    public ParkingInfractionReport saveParkingInfractionReport(CreateParkingReportDTO reportDTO) {
        ParkingInfractionReport report =  ParkingInfractionReport.builder()
                .id(UUID.randomUUID().toString())
                .location(reportDTO.location())
                .latitude(reportDTO.geoPoint().latitude())
                .longitude(reportDTO.geoPoint().longitude())
                .status("Pendiente")
                .createdAt(LocalDateTime.now())
                .plate(reportDTO.plate())
                .creatorUserId(reportDTO.userId())
                .infractionCode("C1")
                .build();
        if (report.getEvidenceLog().isEmpty()) report.setEvidenceLog(new ArrayList<>());
        report.getEvidenceLog().add(createEvidence(reportDTO.evidenceDTO()));
        User user = userService.findUserByPlate(reportDTO.plate());
        userService.createNotification(user.getId(), "Estas recibiendo una posible comparendo");
        return repository.saveParkingReport(report);
    }

    public Evidence createEvidence(CreateEvidenceDTO evidenceDTO) {
        return Evidence.builder()
                .id(UUID.randomUUID().toString())
                .photoUrl(evidenceDTO.photoUrl())
                .submitByUserId(evidenceDTO.userId())
                .timestamp(LocalDateTime.now())
                .build();
    }

    public ParkingInfractionReport verifyInfraction(String id, CreateEvidenceDTO evidenceDto) {
        ParkingInfractionReport report = repository.findParkingReportById(id).orElseThrow(() -> new ResourceNotFoundException("Parking infraction report not found"));
        if (report.getEvidenceLog().isEmpty()) report.setEvidenceLog(new ArrayList<>());
        LocalDateTime deadline = report.getCreatedAt().plusMinutes(EVIDENCE_WINDOW_MINUTES);
        LocalDateTime now = LocalDateTime.now();
        if (now.isAfter(deadline)) {
            throw new RuntimeException(
                    "Time limit expired. Cannot add evidence to report: " + id
            );
        }
        if (report.getEvidenceLog().isEmpty()) report.setEvidenceLog(new ArrayList<>());
        report.getEvidenceLog().add(createEvidence(evidenceDto));
        if (report.getEvidenceLog().size() == 3 && report.getStatus().equalsIgnoreCase("Pendiente")) report.setStatus("Verficado");
        return repository.saveParkingReport(report);
    }


    public ParkingInfractionReport getParkingReport(String id) {
        return repository.findParkingReportById(id).orElseThrow(() -> new ResourceNotFoundException("Parking infraction report not found"));
    }
}
