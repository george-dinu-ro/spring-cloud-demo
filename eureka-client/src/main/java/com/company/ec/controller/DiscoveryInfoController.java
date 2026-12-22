package com.company.ec.controller;

import com.company.ec.service.DiscoveryInfoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/service-discovery")
@RestController
@RequiredArgsConstructor
public class DiscoveryInfoController {

    private final DiscoveryInfoService discoveryInfoService;

    @GetMapping
    List<String> getServices() {
        return discoveryInfoService.getServices();
    }

}
