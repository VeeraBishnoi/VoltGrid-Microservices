package com.example.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.SlotBooking;

public interface SlotBookingRepository extends JpaRepository<SlotBooking, Long> {

}
