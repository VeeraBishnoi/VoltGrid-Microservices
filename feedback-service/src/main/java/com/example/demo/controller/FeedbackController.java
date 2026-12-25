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
import com.example.demo.client.StationClient;
import com.example.demo.client.UserClient;
import com.example.demo.dao.FeedbackRepository;
import com.example.demo.model.Feedback;

@RequestMapping("/feedback")
@RestController
public class FeedbackController {
	private final FeedbackRepository  feedbackRepository;
	private final UserClient userCLient;
	private final StationClient stationClient;
	private final ChargingClient chargingClient;
	public FeedbackController(FeedbackRepository feedbackRepository, UserClient userCLient, StationClient stationClient,
			ChargingClient chargingClient) {
		super();
		this.feedbackRepository = feedbackRepository;
		this.userCLient = userCLient;
		this.stationClient = stationClient;
		this.chargingClient = chargingClient;
	}
	
	@PostMapping
	public ResponseEntity<?>addFeedback(@RequestBody Feedback feedback)
	{
	try
	{
		userCLient.findUserById(feedback.getUserId());
	}
	catch(Exception e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user id not found");
	}
	try
	{
		stationClient.findStationById(feedback.getStationId());
	}
	catch(Exception e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station id not found");
	}
	try
	{
		chargingClient.findChargingById(feedback.getSessionId());
	}
	catch(Exception e)
	{
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body("session id not found");
	}
	Feedback feed=new Feedback();
	feed.setUserId(feedback.getUserId());
	feed.setStationId(feedback.getStationId());
	feed.setSessionId(feedback.getSessionId());
	feed.setRating(feedback.getRating());
	feed.setComments(feedback.getComments());
	feed.setFeedbackDate(LocalDate.now());
	feedbackRepository.save(feed);
	return new ResponseEntity<>(feed,HttpStatus.CREATED);
	}
	@PutMapping("/{id}")
	public ResponseEntity<?>updateFeedback(@PathVariable("id")long id,@RequestBody Feedback feedback)
	{
		try
		{
			userCLient.findUserById(feedback.getUserId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("user id not found");
		}
		try
		{
			chargingClient.findChargingById(feedback.getSessionId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("session id not found");
		}
		try {
			stationClient.findStationById(feedback.getStationId());
		}
		catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("station id not found");
		}
		if(feedbackRepository.existsById(id))
		{
			feedback.setId(id);
			feedback.setFeedbackDate(LocalDate.now());
			feedbackRepository.save(feedback);
			return ResponseEntity.ok(feedback);
		}
		return ResponseEntity.notFound().build();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Feedback>findFeedbackById(@PathVariable("id")long id)
	{
	Feedback feed=feedbackRepository.findById(id).orElse(null);
	if(feed==null)
	{
		return ResponseEntity.notFound().build();
	}
		return ResponseEntity.ok(feed);
	}
	
	@GetMapping
	public ResponseEntity<List<Feedback>> findAllFeedback()
	{
		List<Feedback>feed=feedbackRepository.findAll();
		return ResponseEntity.ok(feed);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<?>deleteFeedback(@PathVariable("id")long id)
	{
		if(feedbackRepository.existsById(id))
		{
			feedbackRepository.deleteById(id);
			return ResponseEntity.noContent().build();
		}
		return ResponseEntity.notFound().build();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
