package indigodev.com.co.muevetectg.backend.service;

import indigodev.com.co.muevetectg.backend.dto.report.CreateCongestionReport;
import indigodev.com.co.muevetectg.backend.exception.ResourceNotFoundException;
import indigodev.com.co.muevetectg.backend.model.DattAgent;
import indigodev.com.co.muevetectg.backend.model.report.CongestionReport;
import indigodev.com.co.muevetectg.backend.repository.InMemoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class CongestionReportService {

    private final InMemoryRepository repository;
    private static final String ACTIVE_STATUS = "Activo";
    private static final String PENDING_STATUS = "Pendiente";

    @Autowired
    public CongestionReportService(InMemoryRepository repository) {
        this.repository = repository;
    }


    public List<CongestionReport> getAllActiveReports() {
        return repository.findAllActiveReports();
    }

    public CongestionReport createReport(CreateCongestionReport congestionReportDto) {
        CongestionReport congestionReport = CongestionReport.builder()
                .id((UUID.randomUUID().toString()))
                .location(congestionReportDto.location())
                .latitude(congestionReportDto.geoPointDTO().latitude())
                .longitude(congestionReportDto.geoPointDTO().longitude())
                .status(PENDING_STATUS)
                .createdAt(LocalDateTime.now())
                .issue(congestionReportDto.issues())
                .impact(congestionReportDto.impact())
                .isVirtual(false)
                .dattAgents(new ArrayList<>())
                .build();

        return repository.saveReport(congestionReport);
    }

    public CongestionReport updateReportStatus(String id, String newStatus) {
        CongestionReport congestionReport = repository.findReportById(id)
                .orElseThrow(() -> new ResourceNotFoundException("CongestionReport not found with id: " + id));

        congestionReport.setStatus(newStatus);
        return repository.saveReport(congestionReport);
    }

    public CongestionReport assignAgentToReport(String reportId, String agentId) {
        CongestionReport congestionReport = repository.findReportById(reportId)
                .orElseThrow(() -> new ResourceNotFoundException("CongestionReport not found with id: " + reportId));
        DattAgent agent = repository.findAgentById(agentId)
                .orElseThrow(() -> new ResourceNotFoundException("Agent not found with id: " + agentId));
        if(congestionReport.getDattAgents().isEmpty()) congestionReport.setDattAgents(new ArrayList<>());
        if (agent.isInService() &&  congestionReport.getDattAgents().stream().noneMatch(a -> a.getId().equals(agentId))) {
            congestionReport.getDattAgents().add(agent);
            congestionReport.setStatus(ACTIVE_STATUS);
            return repository.saveReport(congestionReport);
        }
        return congestionReport;
    }

    public List<CongestionReport> findReportsByStatus(String status) {
        return repository.findReportsByStatus(status);
    }

}