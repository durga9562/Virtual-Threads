package com.virtualthread.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.virtualthread.service.CustomerService;
import com.virtualthread.service.PlatformReportService;
import com.virtualthread.service.VirtualReportService;

@RestController
@RequestMapping("/reports")
public class ReportsController {
	
	@Autowired
	public CustomerService customerService;
	
	@Autowired
	public PlatformReportService platformReportService;
	
	@Autowired
	public VirtualReportService virtualReportService;

	@PostMapping("/{region}")
    public ResponseEntity<String> generateReport(@PathVariable String region) {
		customerService.generateReportForRegion(region);
        return ResponseEntity.ok( "✅ report started for region: " + region);
    }
	
	 @PostMapping("/platform/{region}")
	    public ResponseEntity<String> generateReportPlatform(@PathVariable String region) {
	        platformReportService.generateReportForRegion(region);
	        return ResponseEntity.ok( "✅ Platform report started for region: " + region);
	    }

	    @PostMapping("/virtual/{region}")
	    public ResponseEntity<String> generateReportVirtual(@PathVariable String region) {
	        virtualReportService.generateReportForRegion(region);
	        return ResponseEntity.ok( "✅ Virtual report started for region: " + region);
	    }
}
