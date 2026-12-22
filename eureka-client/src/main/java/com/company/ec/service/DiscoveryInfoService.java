package com.company.ec.service;

import lombok.RequiredArgsConstructor;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DiscoveryInfoService {

    private final DiscoveryClient discoveryClient;

    public List<String> getServices() {
        return discoveryClient.getServices();
    }

}
