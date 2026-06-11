package com.coddingshuttle.arpit.SpringBoot;

import com.coddingshuttle.arpit.SpringBoot.entities.UserEntity;
import com.coddingshuttle.arpit.SpringBoot.services.JWTService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ApplicationTests {

	@Autowired
	private JWTService jwtService;

	@Test
	void contextLoads() {

//		UserEntity user=new UserEntity(4l,"a@gmail.com","1234","ujun");
//
//		String token=jwtService.generateToken(user);
//
//		System.out.println(token);
//		Long id=jwtService.getUserIdFromToken(token);
//		System.out.println(id);
	}

}
