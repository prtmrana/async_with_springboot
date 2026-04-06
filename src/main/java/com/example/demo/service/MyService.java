package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.MyDto;
import com.example.demo.entity.MyEntity;
import com.example.demo.repository.MyRepository;

@Service
public class MyService {

	@Autowired
	private MyRepository myRepository;
	
	@Async
	private void checkAllDetails() {
		System.out.println("private method inside async");
		
	}
	
	@Async
	public MyDto saveAllDetails(MyDto userDto) {
		System.out.println("reached here");
		 try {
			 MyEntity myEntity= MyEntity.builder()
			    .id(userDto.getId())
			    .name(userDto.getName())
			    .address(userDto.getAddress())
			    .build();
			    
			   myRepository.save(myEntity);
			    
	            Thread.sleep(5 * 60 * 1000);
	        } catch (Exception e) {}

	        System.out.println("process done" );
	    
		
		return MyDto.builder()
				.id(111l)
				.name("Preetam Singh")
				.address("Nerul Mumbai")
				.build();
	}

	public MyDto getUser(Long id) {
		
		Optional<MyEntity> myEntity=myRepository.findById(id);
		if(myEntity.isPresent()) {
			
			return MyDto.builder()
					.id(myEntity.get().getId())
					.name(myEntity.get().getName())
					.address(myEntity.get().getAddress())
					.present(true)
					.build();
			
		}
		
		return MyDto.builder()
				.present(false)
				.build();
		
		
	}
	
	
}
