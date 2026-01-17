package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SpringRestController {

	@GetMapping("/save")
	public ResponseEntity<String>resgister(){
		return new ResponseEntity<String>("Welcome To REST-API",HttpStatus.OK);
	}
}
