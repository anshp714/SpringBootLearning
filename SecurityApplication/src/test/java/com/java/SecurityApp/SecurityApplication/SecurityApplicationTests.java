package com.java.SecurityApp.SecurityApplication;

import com.java.SecurityApp.SecurityApplication.entities.User;
import com.java.SecurityApp.SecurityApplication.services.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SecurityApplicationTests {

	@Autowired
	private JwtService jwtService;

	@Test
	void contextLoads() {
		User user = new User(4L, "ansh@gmail.com", "1234", "ansh");

		String token = jwtService.generateAccessToken(user);
		System.out.println(token);

		Long id = jwtService.getUserIdFromToken(token);
		System.out.println(id);
	}



}
