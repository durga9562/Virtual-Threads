package com.virtualthread.service;

//import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.log;

import java.util.List;
import java.util.concurrent.Executor;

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
public class VirtualReportService {
	
	private static final Logger log = LoggerFactory.getLogger(CustomerService.class);

    @Autowired
    private CustomerRespository repository;

    @Autowired
    private Executor virtualThreadExecutor ;



    public void generateReportForRegion(String region) {

        virtualThreadExecutor.execute(()->{
            log.info("Virtual generating report for region: {} | {}", region, Thread.currentThread());

            List<Customer> customers = repository.findByRegion(region);//1
            try {
                CustomerUtil.writeCustomersToCsv("virtual_" + region, customers);//2
            } catch (Exception e) {
                System.out.println("❌ Virtual Error writing report for region: " + region);
            }
        });

    }
}