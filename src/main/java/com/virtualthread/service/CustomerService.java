package com.virtualthread.service;


import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.virtualthread.entity.Customer;
import com.virtualthread.repository.CustomerRespository;
import com.virtualthread.util.CustomerUtil;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class CustomerService {
	
	private static final Logger log = LoggerFactory.getLogger(CustomerService.class);

	@Autowired
	public CustomerRespository customerRespository;
	
	public void generateReportForRegion(String region) {

        log.info("generating report for region: {} | {}", region, Thread.currentThread());

        List<Customer> customers = customerRespository.findByRegion(region);//1
        try {
            CustomerUtil.writeCustomersToCsv("simple_" + region, customers);//2
        } catch (Exception e) {
            System.out.println("❌ Error writing report for region: " + region);
        }
	}
}
