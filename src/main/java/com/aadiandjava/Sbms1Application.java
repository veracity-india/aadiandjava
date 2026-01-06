package com.aadiandjava;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class Sbms1Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context=
				SpringApplication.run(Sbms1Application.class, args);
	}

}
