package com.api.APIGateway.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/demo")
public class ControllerClass {

	
	@GetMapping("/get")
	public ResponseEntity<String> getMethod() {
		
		return  ResponseEntity.ok("Welcome to Java Developer");
	}
}
