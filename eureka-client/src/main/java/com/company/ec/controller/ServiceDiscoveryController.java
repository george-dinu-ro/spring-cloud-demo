package com.company.ec.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/service-discovery")
@RestController
@RequiredArgsConstructor
public class ServiceDiscoveryController {

    private final DiscoveryClient discoveryClient;

    @GetMapping
    List<String> getRunningServices() {
        return discoveryClient.getServices();
    }

}
