package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Dto.MyDto;
import com.example.demo.service.MyService;

@RestController
@RequestMapping("/api")
public class MyController {

	@Autowired
	private MyService myService;
	
	@PostMapping("/saveAllDetails")
	public ResponseEntity<MyDto> saveAllDetails(@RequestBody MyDto userDto) {
		MyDto dto=myService.saveAllDetails(userDto);
		
		return ResponseEntity.ok(dto);
	}
	
	@PostMapping("/checkAllDetails")
	public String checkAllDetails() {
		//myService.checkAllDetails();
		
		return "async with private method";
	}
	
	@GetMapping("/getById/{id}")
	public ResponseEntity<MyDto> getUser(@PathVariable Long id){
		
		return ResponseEntity.ok(myService.getUser(id));
	}
}
