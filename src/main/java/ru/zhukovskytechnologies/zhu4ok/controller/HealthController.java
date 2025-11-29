package ru.zhukovskytechnologies.zhu4ok.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class HealthController {

  @GetMapping("/health")
  public Map<String, String> healthCheck() {
    Map<String, String> response = new HashMap<>();
    response.put("status", "OK");
    response.put("service", "Zhu4ok Server");
    response.put("version", "1.0.0");
    response.put("company", "ZhukovskyTechnologies");
    return response;
  }

  @GetMapping("/info")
  public Map<String, String> serverInfo() {
    Map<String, String> info = new HashMap<>();
    info.put("name", "Zhu4ok Pet Tracking Server");
    info.put("description", "Backend server for GPS pet tracking application");
    info.put("developedBy", "ZhukovskyTechnologies");
    info.put("apiVersion", "v1");
    return info;
  }
}