package com.example.demo.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.client.StationClient;
import com.example.demo.client.UserClient;
import com.example.demo.client.VehicleClient;
import com.example.demo.dao.SlotBookingRepository;
import com.example.demo.model.SlotBooking;

@RequestMapping("/slot")
@RestController
public class SlotBookingController {
	private final SlotBookingRepository slotBookingRepository;
	private final UserClient userClient;
	private final VehicleClient vehicleClient;
	private final StationClient stationClient;
	public SlotBookingController(SlotBookingRepository slotBookingRepository, UserClient userClient,
			VehicleClient vehicleClient, StationClient stationClient) {
		super();
		this.slotBookingRepository = slotBookingRepository;
		this.userClient = userClient;
		this.vehicleClient = vehicleClient;
		this.stationClient = stationClient;
	}
	
	
	
	@PostMapping
	public ResponseEntity<?>addSlotBooking(@RequestBody SlotBooking slotBooking)
	{
		try
		{
			userClient.findUserById(slotBooking.getUserId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user id not available");
		}
		
		try
		{
			vehicleClient.findVehicleById(slotBooking.getVehicleId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("vehicle id not available");
		}
		
		try
		{
			stationClient.findStationById(slotBooking.getStationId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station id not available");
		}
		SlotBooking slotBooking2=new SlotBooking();
		slotBooking2.setBookingStatus(slotBooking.getBookingStatus());
		slotBooking2.setStationId(slotBooking.getStationId());
		slotBooking2.setTimeSlot(slotBooking.getTimeSlot());
		slotBooking2.setUserId(slotBooking.getUserId());
		slotBooking2.setVehicleId(slotBooking.getVehicleId());
		slotBooking2.setBookingDate(LocalDate.now());
		slotBookingRepository.save(slotBooking2);
		return new ResponseEntity<>(slotBooking2,HttpStatus.CREATED);
	}
	@PutMapping("/{id}")
	public ResponseEntity<?>updateSlotBooking(@PathVariable("id")long id,@RequestBody SlotBooking slotBooking)
	{
		try
		{
			userClient.findUserById(slotBooking.getUserId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user id not available");
		}
		try {
			vehicleClient.findVehicleById(slotBooking.getVehicleId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("vehicle id not available");
		}
		try
		{
			stationClient.findStationById(slotBooking.getStationId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station id not available");
		}
		
		if(slotBookingRepository.existsById(id))
		{
			slotBooking.setId(id);
			slotBooking.setBookingDate(LocalDate.now());
			slotBookingRepository.save(slotBooking);
			return ResponseEntity.ok(slotBooking);
		}
		return ResponseEntity.notFound().build();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<SlotBooking>findSlotBookingById(@PathVariable("id")long id)
	{
	SlotBooking slot=slotBookingRepository.findById(id).orElse(null);
	if(slot==null)
	{
		return ResponseEntity.notFound().build();
	}
	return ResponseEntity.ok(slot);
	}
	
	@GetMapping
	public ResponseEntity<List<SlotBooking>> findAllSlotBooking()
	{
		List<SlotBooking>slot=slotBookingRepository.findAll();
		return ResponseEntity.ok(slot);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?>deleteSlotBooking(@PathVariable ("id")long id)
	{
		if(slotBookingRepository.existsById(id))
		{
			slotBookingRepository.deleteById(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
	

}































