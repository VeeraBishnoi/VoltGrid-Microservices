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

import com.example.demo.client.ChargingClient;
import com.example.demo.client.UserClient;
import com.example.demo.dao.BillingRepository;
import com.example.demo.model.Billing;

@RequestMapping("/billing")
@RestController
public class BillingController {
private final BillingRepository billingRepository;
private final UserClient userClient;
private final ChargingClient chargingClient;
public BillingController(BillingRepository billingRepository, UserClient userClient, ChargingClient chargingClient) {
	super();
	this.billingRepository = billingRepository;
	this.userClient = userClient;
	this.chargingClient = chargingClient;
}

@PostMapping
public ResponseEntity<?> addBill(@RequestBody Billing bill)
{
	try {
		userClient.findUserById(bill.getUserId());
	}
	catch(Exception e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user id not available");
	}
	try
	{
		chargingClient.findChargingById(bill.getSessionId());
	}
	catch(Exception e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("session id not available");
	}
	
	Billing bill2=new Billing();
	bill2.setBillingDate(LocalDate.now());
	bill2.setPaymentMode(bill.getPaymentMode());
	bill2.setPaymentStatus(bill.getPaymentStatus());
	bill2.setSessionId(bill.getSessionId());
	bill2.setTotalAmount(bill.getTotalAmount());
	bill2.setUserId(bill.getUserId());
	billingRepository.save(bill2);
	return new ResponseEntity<>(bill2,HttpStatus.CREATED);
}

@PutMapping("/{id}")
public ResponseEntity<?>updateBill(@PathVariable("id")long id,@RequestBody Billing bill)
{
	try
	{
		userClient.findUserById(bill.getUserId());
	}
	catch(Exception e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user id not available");
	}
	try
	{
		chargingClient.findChargingById(bill.getSessionId());
	}
	catch(Exception e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("session id not found");
	}
	if(billingRepository.existsById(id))
	{
		bill.setId(id);
		bill.setBillingDate(LocalDate.now());
		billingRepository.save(bill);
		return ResponseEntity.ok(bill);
	}
	return ResponseEntity.notFound().build();
}
@GetMapping("/{id}")
public ResponseEntity<Billing>findBillById(@PathVariable("id")long id)
{
	Billing bill=billingRepository.findById(id).orElse(null);
	if(bill==null)
	{
		return ResponseEntity.notFound().build();
	}
	return ResponseEntity.ok(bill);
}
@GetMapping
public ResponseEntity<List<Billing>>findAllBill()
{
	List<Billing>bill=billingRepository.findAll();
	return ResponseEntity.ok(bill);
}
@DeleteMapping("/{id}")
public ResponseEntity<?>deleteBill(@PathVariable("id")long id)
{
	if(billingRepository.existsById(id))
			{
		billingRepository.deleteById(id);
		return ResponseEntity.noContent().build();
			}
	return ResponseEntity.notFound().build();
}





































}
