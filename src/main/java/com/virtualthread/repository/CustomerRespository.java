package com.virtualthread.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.virtualthread.entity.Customer;

@Repository
public interface CustomerRespository extends JpaRepository<Customer, Long> {

	List<Customer> findByRegion(String region);
}
