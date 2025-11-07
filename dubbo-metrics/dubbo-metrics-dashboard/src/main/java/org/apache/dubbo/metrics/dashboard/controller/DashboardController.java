package org.apache.dubbo.metrics.dashboard.controller;

import org.apache.dubbo.metrics.dashboard.metadata.MetadataClient;
import org.apache.dubbo.metrics.dashboard.model.ServiceInterface;
import org.apache.dubbo.metrics.dashboard.model.ServiceStats;
import org.apache.dubbo.metrics.dashboard.registry.RegistryClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Dashboard Controller
 */
@Controller
@RequestMapping("/")
public class DashboardController {
    @Autowired
    private RegistryClient registryClient;

    @Autowired
    private MetadataClient metadataClient;

    /**
     * Index page - show all applications
     */
    @GetMapping("")
    public String index(Model model) {
        try {
            List<String> applications = registryClient.getApplications();
            model.addAttribute("applications", applications != null ? applications : new ArrayList<>());
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("applications", new ArrayList<>());
        }
        return "index";
    }

    /**
     * Application page - show all services for an application
     */
    @GetMapping("/application/{appName}")
    public String application(@PathVariable String appName, Model model) {
        try {
            List<String> services = registryClient.getServices(appName);
            model.addAttribute("appName", appName);
            model.addAttribute("services", services != null ? services : new ArrayList<>());
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("appName", appName);
            model.addAttribute("services", new ArrayList<>());
        }
        return "application";
    }

    /**
     * Service page - show service details
     */
    @GetMapping("/service/{serviceKey}")
    public String service(@PathVariable String serviceKey, Model model) {
        try {
            // TODO: Get service details from metadata
            ServiceInterface serviceInterface = new ServiceInterface();
            serviceInterface.setServiceKey(serviceKey);
            model.addAttribute("service", serviceInterface);
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("service", new ServiceInterface());
        }
        return "service";
    }

    /**
     * API for service statistics
     */
    @GetMapping("/api/stats/{serviceKey}")
    @ResponseBody
    public ServiceStats getServiceStats(@PathVariable String serviceKey) {
        // TODO: Implement statistics retrieval
        ServiceStats stats = new ServiceStats();
        stats.setServiceKey(serviceKey);
        stats.setTotalCalls(1000);
        stats.setSuccessCalls(950);
        stats.setFailedCalls(50);
        stats.setSuccessRate(95.0);
        stats.setAvgResponseTime(150);
        stats.setMaxResponseTime(500);
        stats.setMinResponseTime(50);
        return stats;
    }

    /**
     * API for testing service invocation
     */
    @PostMapping("/api/test/{serviceKey}")
    @ResponseBody
    public String testService(@PathVariable String serviceKey, @RequestBody String params) {
        // TODO: Implement service invocation testing
        return "{\"result\": \"success\", \"data\": \"Test response\", \"message\": \"Service invoked successfully\"}";
    }
}
