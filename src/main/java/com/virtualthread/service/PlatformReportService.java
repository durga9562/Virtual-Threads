package com.virtualthread.service;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.virtualthread.entity.Customer;
import com.virtualthread.repository.CustomerRespository;
import com.virtualthread.util.CustomerUtil;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class PlatformReportService {
	
	private static final Logger log = LoggerFactory.getLogger(CustomerService.class);

    @Autowired
    private CustomerRespository repository;


    Executor executor= Executors.newFixedThreadPool(5);

    public void generateReportForRegion(String region) {

        executor.execute(()->{
            log.info("Platform generating report for region: {} | {}", region, Thread.currentThread());

            List<Customer> customers = repository.findByRegion(region);//1
            try {
                CustomerUtil.writeCustomersToCsv("platform_" + region, customers);//2
            } catch (Exception e) {
                System.out.println("❌ Platform Error writing report for region: " + region);
            }
        });

    }
}