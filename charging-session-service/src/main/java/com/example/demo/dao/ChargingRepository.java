package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.Charging;

public interface ChargingRepository extends JpaRepository<Charging, Long> {

}
