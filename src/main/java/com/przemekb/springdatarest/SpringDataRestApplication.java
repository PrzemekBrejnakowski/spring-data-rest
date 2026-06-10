package com.przemekb.springdatarest;

import com.przemekb.springdatarest.entity.User;
import com.przemekb.springdatarest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringDataRestApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringDataRestApplication.class, args);
	}

	@Autowired
	UserRepository userRepository;

	@Override
	public void run(String... args) throws Exception {

		User user = User.builder()
				.firstName("John")
				.lastName("Doe")
				.email("doe@luv2code.com")
				.build();

		userRepository.save(user);

		User user1 = User.builder()
				.firstName("John")
				.lastName("Cena")
				.email("cena@luv2code.com")
				.build();

		userRepository.save(user1);

		User user2 = User.builder()
				.firstName("Mary")
				.lastName("Jane")
				.email("jane@luv2code.com")
				.build();

		userRepository.save(user2);

		User user3 = User.builder()
				.firstName("Elton")
				.lastName("John")
				.email("john@luv2code.com")
				.build();

		userRepository.save(user3);

		User user4 = User.builder()
				.firstName("Lu")
				.lastName("Kan")
				.email("kan@mortal-combat.com")
				.build();

		userRepository.save(user4);
	}
}
