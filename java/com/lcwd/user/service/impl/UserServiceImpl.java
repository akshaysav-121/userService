package com.lcwd.user.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.lcwd.user.service.entities.Hotel;
import com.lcwd.user.service.entities.Rating;
import com.lcwd.user.service.entities.User;

import com.lcwd.user.service.reposirories.UserRepository;
import com.lcwd.user.service.service.UserService;
import com.lcwd.user.service.exception.ResourseNotFoundException;
import com.lcwd.user.service.external.services.HotelService;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;
	@Autowired
	private RestTemplate restTemplate;
	@Autowired
	private HotelService hotelService;

	private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

	@Override
	public User CreateUser(User user) {
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public User getUser(long userId) {
		// get user from database with the help of user repository

		User user = userRepository.findById(userId)
				.orElseThrow(() -> new ResourseNotFoundException("User with this id is not found: " + userId));

		Rating[] ratings = restTemplate.getForObject(
		        "http://RatingService/ratings/users/" + user.getUserId(),
		        Rating[].class
		);


		logger.info("Fetched ratings for user {}: {}", Arrays.toString(ratings));
		
		user.setRatings(Arrays.asList(ratings));
		
		List<Rating> ratingList = Arrays.stream(ratings)
		.map(rating->
		{
			
			//1st way to communicate 2 microservices in synchronous way
			
			//use restTemplate
			
			//api call to hotel service to get the hotel
			//http://localhost:8081/hotels/152
			
					/*
					 * ResponseEntity<Hotel> forEntity =
					 * restTemplate.getForEntity("http://HotelService/hotels/"+ rating.getHotelId(),
					 * Hotel.class);
					 * Hotel hotel=forEntity.getBody();
					 */			
			
			//2nd way to communicate 2 micro services
			
			//use feign client 
		 
			Hotel hotel = hotelService.getHotel(rating.getHotelId());
			
			
			rating.setHotel(hotel);
			//set the hotel to rating
			
			
		
			return rating;
			
		})
		.collect(Collectors.toList());

		// fetch the rating of above user from rating service
		// http://localhost:8090/ratings/users/1
		
		user.setRatings(ratingList);
		
		

		return user;

	}

	@Override
	public void deleteUser(long userId) {
		userRepository.deleteById(userId);

	}

	@Override
	public User updateUser(long userId, User user) {
		return userRepository.save(user);
	}

}
