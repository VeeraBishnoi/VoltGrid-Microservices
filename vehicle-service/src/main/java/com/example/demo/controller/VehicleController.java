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

import com.example.demo.client.UserClient;
import com.example.demo.dao.VehicleRepository;

import com.example.demo.model.Vehicle;

@RestController
@RequestMapping("/vehicle")
public class VehicleController {
	private final VehicleRepository vehicleRepository;
	private final UserClient userClient;
	public VehicleController(VehicleRepository vehicleRepository, UserClient userClient) {
		super();
		this.vehicleRepository = vehicleRepository;
		this.userClient = userClient;
	}
	
	@PostMapping
	public ResponseEntity<?> addVehicle(@RequestBody Vehicle vehicle)
	{
		//ResponseEntity<UserDto> userDto=userClient.findUserById(vehicle.getUserId());//if(userDto==null)//{//return ResponseEntity.notFound().build();//}
		try
		{
			userClient.findUserById(vehicle.getUserId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user id not available");
		}
		
		Vehicle vehicle2=new Vehicle();
		vehicle2.setVehicleModel(vehicle.getVehicleModel());
		vehicle2.setBatteryCapacityKwh(vehicle.getBatteryCapacityKwh());
		vehicle2.setRegistrationNumber(vehicle.getRegistrationNumber());
		vehicle2.setConnectorType(vehicle.getConnectorType());
		vehicle2.setUserId(vehicle.getUserId());
		vehicleRepository.save(vehicle2);
		return new ResponseEntity<>(vehicle2,HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<Vehicle> findVehicleById(@PathVariable("id")long id)
	{
		Vehicle vehicle=vehicleRepository.findById(id).orElse(null);
		if(vehicle==null)
		{
		return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(vehicle);
	}
	
	@GetMapping
	public ResponseEntity<List<Vehicle>> findAllvehicle()
	{
		List<Vehicle> vehicle1=vehicleRepository.findAll();
		return ResponseEntity.ok(vehicle1);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteVehicle(@PathVariable("id")long id)
	{
		if(vehicleRepository.existsById(id)) {
			vehicleRepository.deleteById(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<?> updateVehicle(@PathVariable("id")long id,@RequestBody Vehicle vehicle)
	{
		try
		{
			userClient.findUserById(vehicle.getUserId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user not exists");
		}
		if(vehicleRepository.existsById(id))
		{
			vehicle.setId(id);
			vehicleRepository.save(vehicle);
			return ResponseEntity.ok(vehicle);
		}
		return ResponseEntity.notFound().build();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
