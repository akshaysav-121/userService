package com.lcwd.user.service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lcwd.user.service.entities.User;
import com.lcwd.user.service.reposirories.UserRepository;
import com.lcwd.user.service.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

	@Autowired
	private UserService userService;

	// create new User
	@PostMapping
	public ResponseEntity<User> createUser(@RequestBody User user) {
		User u = userService.CreateUser(user);

		return ResponseEntity.status(HttpStatus.CREATED).body(u);
	}

	// get all users
	@GetMapping("/findAllUsers")
	public ResponseEntity<List<User>> getAllUsers()

	{
		List<User> users = userService.getAllUsers();
		return ResponseEntity.status(HttpStatus.OK).body(users);
	}

	// find user by id
	@GetMapping("/{userId}")
	public ResponseEntity<User> findUser(@PathVariable long userId) {
		User user = userService.getUser(userId);

		return ResponseEntity.status(HttpStatus.OK).body(user);
	}

	// delete user by id
	@DeleteMapping("/{userId}")
	
	public ResponseEntity<String> deleteUser(@PathVariable long userId)
	{
		userService.deleteUser(userId);
		return ResponseEntity.status(HttpStatus.OK).body("User is deleted successfully");
	}

	// update user

	@PutMapping("/updateUser/{userId}")

	public ResponseEntity<User> updateUser(@PathVariable long userId, @RequestBody User user) {
		User u = userService.updateUser(userId, user);
		return ResponseEntity.status(HttpStatus.OK).body(u);
	}
}
