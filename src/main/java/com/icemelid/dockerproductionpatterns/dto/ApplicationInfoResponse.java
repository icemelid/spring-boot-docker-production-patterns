package com.icemelid.dockerproductionpatterns.dto;

public record ApplicationInfoResponse(
        String application,
        String version,
        String environment,
        String javaVersion,
        String framework,
        String status
) {
}