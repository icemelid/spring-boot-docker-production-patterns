package com.icemelid.dockerproductionpatterns.controller;

import com.icemelid.dockerproductionpatterns.dto.ApplicationInfoResponse;
import com.icemelid.dockerproductionpatterns.service.ApplicationInfoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class ApplicationInfoController {

    private final ApplicationInfoService service;

    public ApplicationInfoController(ApplicationInfoService service) {
        this.service = service;
    }

    @GetMapping("/info")
    public ApplicationInfoResponse getApplicationInfo() {
        return service.getApplicationInfo();
    }
}