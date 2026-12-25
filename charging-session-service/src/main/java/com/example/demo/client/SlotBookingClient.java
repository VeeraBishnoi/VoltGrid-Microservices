package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.SlotBookingDto;


@FeignClient(name="slot-booking-service")
public interface SlotBookingClient {
	@GetMapping("/slot/{id}")
	public ResponseEntity<SlotBookingDto>findSlotBookingById(@PathVariable("id")long id);

}
