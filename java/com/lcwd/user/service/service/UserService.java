package com.lcwd.user.service.service;

import java.util.List;

import com.lcwd.user.service.entities.User;

public interface UserService {
	
	//create User
	
	User CreateUser(User user);
	
	//get All users
	
	List<User> getAllUsers();
	
	//find users by id
	
	User getUser(long userId);
	
	//delete user
	
	void deleteUser(long userId);
	
	User updateUser(long userId,User user);

}
