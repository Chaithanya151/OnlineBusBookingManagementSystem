package com.email.service;

import org.modelmapper.ModelMapper;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.email.service.Services.SeatService;

@SpringBootApplication
public class OnlineBusTicketBookingApplication {

	public static void main(String[] args) {
		SpringApplication.run(OnlineBusTicketBookingApplication.class, args);
	}
	
	 @Bean
	    public ModelMapper modelMapper() {
		        return new ModelMapper();
		    }

	    @Bean
	    public SeatService seatService() {
		        return new SeatService();
		    }
	

}
