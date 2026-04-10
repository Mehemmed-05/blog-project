package com.spring.blog;

import com.spring.blog.auth.AuthenticationService;
import com.spring.blog.auth.RegisterRequest;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BlogApplication {

	public static void main(String[] args) {
		SpringApplication.run(BlogApplication.class, args);
	}

    /*@Bean
    public CommandLineRunner commandLineRunner(AuthenticationService service) {
        return args -> {
            RegisterRequest user = RegisterRequest.builder()
                    .name("ali")
                    .email("ali@gmail.com")
                    .password("ali555")
                    .build();

            service.register(user);

            System.out.println("\nUser registered");
        };
    }*/

}
