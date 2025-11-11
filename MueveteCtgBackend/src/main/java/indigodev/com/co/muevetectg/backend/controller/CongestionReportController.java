package indigodev.com.co.muevetectg.backend.controller;

import indigodev.com.co.muevetectg.backend.dto.report.CreateCongestionReport;
import indigodev.com.co.muevetectg.backend.dto.report.StatusUpdateDTO;
import indigodev.com.co.muevetectg.backend.model.report.CongestionReport;
import indigodev.com.co.muevetectg.backend.service.CongestionReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
@CrossOrigin(origins = "http://localhost:5173")
public class CongestionReportController {

    private final CongestionReportService congestionReportService;

    @Autowired
    public CongestionReportController(CongestionReportService congestionReportService) {
        this.congestionReportService = congestionReportService;
    }

    @GetMapping
    public ResponseEntity<List<CongestionReport>> getReports(@RequestParam(required = false) String status) {
        List<CongestionReport> congestionReports = congestionReportService.findReportsByStatus(status);

        if (congestionReports.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(congestionReports);
    }

    @PostMapping
    public CongestionReport createNewReport(@RequestBody CreateCongestionReport congestionReport) {
        return congestionReportService.createReport(congestionReport);
    }

    @PutMapping("/{id}/status")
    public CongestionReport updateStatus(@PathVariable String id, @RequestBody StatusUpdateDTO statusUpdate) {
        return congestionReportService.updateReportStatus(id, statusUpdate.status());
    }
}

