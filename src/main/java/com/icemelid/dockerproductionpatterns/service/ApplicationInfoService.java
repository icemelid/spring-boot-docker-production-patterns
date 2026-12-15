package com.icemelid.dockerproductionpatterns.service;

import com.icemelid.dockerproductionpatterns.config.AppProperties;
import com.icemelid.dockerproductionpatterns.dto.ApplicationInfoResponse;
import org.springframework.stereotype.Service;

@Service
public class ApplicationInfoService {

    private final AppProperties properties;

    public ApplicationInfoService(AppProperties properties) {
        this.properties = properties;
    }

    public ApplicationInfoResponse getApplicationInfo() {

        return new ApplicationInfoResponse(
                properties.name(),
                properties.version(),
                properties.environment(),
                System.getProperty("java.version"),
                "Spring Boot",
                "RUNNING"
        );
    }
}