package com.coddingshuttle.arpit.SpringBoot;

import com.coddingshuttle.arpit.SpringBoot.services.DataService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class Application implements CommandLineRunner {



	@Value("${my.variable}")
	String value;
//	private final DataService dataService;

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		dataService.printMsg();
		System.out.println(value);
	}

}
