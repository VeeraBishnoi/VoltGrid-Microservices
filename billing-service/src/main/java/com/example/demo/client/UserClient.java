package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.UserDto;



@FeignClient(name="user-service")
public interface UserClient {
	@GetMapping("/user/{id}")
	public ResponseEntity<UserDto> findUserById(@PathVariable("id")long id);

}
