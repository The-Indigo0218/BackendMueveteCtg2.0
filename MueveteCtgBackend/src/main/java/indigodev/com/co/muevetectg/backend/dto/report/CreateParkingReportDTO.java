package indigodev.com.co.muevetectg.backend.dto.report;

import indigodev.com.co.muevetectg.backend.dto.tomtom.GeoPointDTO;

public record CreateParkingReportDTO(String location,
                                     GeoPointDTO geoPoint,
                                     String plate,
                                     String userId,
                                     CreateEvidenceDTO evidenceDTO
) {
}
