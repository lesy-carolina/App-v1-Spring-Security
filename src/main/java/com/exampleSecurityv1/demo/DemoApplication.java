package com.exampleSecurityv1.demo;

import com.exampleSecurityv1.demo.entity.UserEntity;
import com.exampleSecurityv1.demo.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;

@SpringBootApplication
public class DemoApplication  implements CommandLineRunner {


    private final UserRepository repo;
    private final PasswordEncoder encode;

    public DemoApplication(UserRepository repo, PasswordEncoder encode) {
        //

        this.repo = repo;
        this.encode = encode;
    }
/**/



	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {

        if(repo.findByUsername("pepe").isEmpty()){
             repo.save(new UserEntity( "pepe" , encode.encode ("1253"), true, Arrays.asList("ADMIN")));
        }
        if(repo.findByUsername("maria").isEmpty()){
            repo.save(new UserEntity( "pepe" , encode.encode ("1553"), true, Arrays.asList("USER")));
        }
        if(repo.findByUsername("carmen").isEmpty()){
            repo.save(new UserEntity( "pepe" ,encode.encode ("1153"), true, Arrays.asList("USER")));
        }
    }
}
