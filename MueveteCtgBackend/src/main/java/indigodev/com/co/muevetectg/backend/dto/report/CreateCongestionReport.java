package indigodev.com.co.muevetectg.backend.dto.report;

import indigodev.com.co.muevetectg.backend.dto.tomtom.GeoPointDTO;

public record CreateCongestionReport(String location, GeoPointDTO geoPointDTO, String issues, String impact ) {
}
