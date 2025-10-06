package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.service.TargetService;

@SpringBootApplication
public class AopSampleApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(AopSampleApplication.class, args);
	}
	
	
	
	private final TargetService targetService;
	
	public AopSampleApplication( TargetService targetService ) {
	  this.targetService = targetService;
	}
	
	
	
	@Override
	public void run( String... args ) throws Exception {
	  targetService.sayHello( "太郎" );
	  System.out.println( "================" );
	  targetService.sayGoodbye( "花子" );
	  return; 
	}

}
