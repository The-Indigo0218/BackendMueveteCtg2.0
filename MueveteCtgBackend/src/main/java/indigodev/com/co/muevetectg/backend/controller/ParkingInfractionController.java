package indigodev.com.co.muevetectg.backend.controller;

import indigodev.com.co.muevetectg.backend.dto.report.CreateEvidenceDTO;
import indigodev.com.co.muevetectg.backend.dto.report.CreateParkingReportDTO;
import indigodev.com.co.muevetectg.backend.model.report.ParkingInfractionReport;
import indigodev.com.co.muevetectg.backend.service.ParkingInfractionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/infractions")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class ParkingInfractionController {

    private final ParkingInfractionService parkingInfractionService;

    @PostMapping
    public ParkingInfractionReport createParkingTicket(@RequestBody CreateParkingReportDTO parkingReportDTO) {
        return parkingInfractionService.saveParkingInfractionReport(parkingReportDTO);
    }

    @PostMapping("/{id}/verify")
    public ParkingInfractionReport verifyParkingTicket(@PathVariable String id, @RequestBody CreateEvidenceDTO evidenceDTO) {
        return parkingInfractionService.verifyInfraction(id, evidenceDTO);
    }

}
