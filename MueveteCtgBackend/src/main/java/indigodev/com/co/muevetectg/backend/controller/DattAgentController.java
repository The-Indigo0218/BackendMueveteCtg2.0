package indigodev.com.co.muevetectg.backend.controller;

import indigodev.com.co.muevetectg.backend.model.DattAgent;
import indigodev.com.co.muevetectg.backend.model.report.CongestionReport;
import indigodev.com.co.muevetectg.backend.service.DattAgentService;
import indigodev.com.co.muevetectg.backend.service.CongestionReportService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5173"})
public class DattAgentController {

    private final CongestionReportService congestionReportService;
    private final DattAgentService dattAgentService; // 1. Inyectamos el nuevo servicio

    public DattAgentController(CongestionReportService congestionReportService, DattAgentService dattAgentService) {
        this.congestionReportService = congestionReportService;
        this.dattAgentService = dattAgentService; // 2. Lo inicializamos en el constructor
    }

    @GetMapping("/agents/available")
    public List<DattAgent> getAvailableAgents() {
        return dattAgentService.getAvailableAgents();
    }

    @PostMapping("/reports/{reportId}/assign/{agentId}")
    public CongestionReport assignAgent(@PathVariable String reportId, @PathVariable String agentId) {
        return congestionReportService.assignAgentToReport(reportId, agentId);
    }

    @PutMapping("/datt/{dattAgentId}/active")
    public DattAgent activateDattAgent(@PathVariable String dattAgentId, boolean status) {
        return dattAgentService.updateDattAgentStatus(dattAgentId, status);
    }
}
