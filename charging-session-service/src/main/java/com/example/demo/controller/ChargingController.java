package com.example.demo.controller;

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

import com.example.demo.client.SlotBookingClient;
import com.example.demo.client.StationClient;
import com.example.demo.client.VehicleClient;
import com.example.demo.dao.ChargingRepository;
import com.example.demo.model.Charging;

@RequestMapping("/charging")
@RestController
public class ChargingController {
	private final ChargingRepository chargingRepository;
	private final SlotBookingClient slotBookingClient;
	private final StationClient stationClient;
	private final VehicleClient vehicleClient;
	public ChargingController(ChargingRepository chargingRepository, SlotBookingClient slotBookingClient,
			StationClient stationClient, VehicleClient vehicleClient) {
		super();
		this.chargingRepository = chargingRepository;
		this.slotBookingClient = slotBookingClient;
		this.stationClient = stationClient;
		this.vehicleClient = vehicleClient;
	}
	
	@PostMapping
	public ResponseEntity<?>addCharging(@RequestBody Charging charging)
	{
		try
		{
			slotBookingClient.findSlotBookingById(charging.getBookingId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("booking id not available");
		}
		try
		{
			vehicleClient.findVehicleById(charging.getVehicleId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("vehicle id not available");
		}
		try
		{
			stationClient.findStationById(charging.getStationId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station id not available");
		}
		Charging charge=new Charging();
		charge.setBookingId(charging.getBookingId());
		charge.setDurationMinutes(charging.getDurationMinutes());
		charge.setSessionStatus(charging.getSessionStatus());
		charge.setStationId(charging.getStationId());
		charge.setUnitsConsumed(charging.getUnitsConsumed());
		charge.setVehicleId(charging.getVehicleId());
		chargingRepository.save(charge);
		return new ResponseEntity<>(charge,HttpStatus.CREATED);
		
	}
	@PutMapping("/{id}")
	public ResponseEntity<?> updateCharging(@PathVariable("id")long id,@RequestBody Charging charging)
	{
		try
		{
			slotBookingClient.findSlotBookingById(charging.getBookingId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("booking id not available");
		}
		try {
			vehicleClient.findVehicleById(charging.getVehicleId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("vehicle id not available");
					
		}
		try
		{
			stationClient.findStationById(charging.getStationId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station id not found");
		}
		
		if(chargingRepository.existsById(id))
		{
			charging.setId(id);
			chargingRepository.save(charging);
			return ResponseEntity.ok(charging);
		}
		return ResponseEntity.notFound().build();
		
	}
	@GetMapping("/{id}")
	public ResponseEntity<Charging> findChargingById(@PathVariable("id")long id)
	{
		Charging charge=chargingRepository.findById(id).orElse(null);
		if(charge==null)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(charge);
	}
	
	@GetMapping
	public ResponseEntity<List<Charging>> findAllCharging()
	{
		List<Charging>charge=chargingRepository.findAll();
		return ResponseEntity.ok(charge);
	}
	@DeleteMapping("/{id}")
		public ResponseEntity<?>deleteCharging(@PathVariable("id")long id)
		{
			if(chargingRepository.existsById(id))
			{
				chargingRepository.deleteById(id);
				return ResponseEntity.noContent().build();
			}
			return ResponseEntity.notFound().build();
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	


