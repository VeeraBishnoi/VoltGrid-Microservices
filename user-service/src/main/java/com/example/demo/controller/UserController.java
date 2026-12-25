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

import com.example.demo.dao.UserRepository;
import com.example.demo.model.User;

@RequestMapping("/user")
@RestController
public class UserController {
	
	private UserRepository userRepository;

	public UserController(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}

	@PostMapping
	public ResponseEntity<User> addUser(@RequestBody User user)
	{
		User user1=userRepository.save(user);
		return new ResponseEntity<>(user1,HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<User> findUserById(@PathVariable("id")long id)
	{
		User user=userRepository.findById(id).orElse(null);
		if(user==null)
		{
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(user);
	}
	
	@GetMapping
	public ResponseEntity<List<User>> findAllUser()
	{
		List<User> user1 =userRepository.findAll();
		return ResponseEntity.ok(user1);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteUser(@PathVariable("id")long id)
	{
		if(userRepository.existsById(id))
		{
			userRepository.deleteById(id);
			return ResponseEntity.noContent().build();
		}
		//String status=userRepository.deleteById(id);
		//if(status!=0)
		//{
			//return ResponseEntity.noContent().build();
		//}
		return ResponseEntity.notFound().build();
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<User> updateUser(@PathVariable("id")long id,@RequestBody User user)
	{
		if(userRepository.existsById(id))
		{
			user.setId(id);
			userRepository.save(user);
			return ResponseEntity.ok(user);
		}
		return ResponseEntity.notFound().build();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
