package com.example.usermanagement;

	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;
	import org.springframework.web.bind.annotation.*;

	import java.util.List;

	@RestController
	public class UserController {

	    private final UserService userService;

	    public UserController(UserService userService) {
	        this.userService = userService;
	    }

	    @PostMapping("/api/users")
	    public ResponseEntity<User> createUser(@RequestBody User user) {
	        return new ResponseEntity<>(userService.createUser(user), HttpStatus.CREATED);
	    }

	    @GetMapping("/api/users/{id}")
	    public ResponseEntity<User> getUserById(@PathVariable Long id) {
	        return ResponseEntity.ok(userService.getUserById(id));
	    }

	    @GetMapping("/api/users")
	    public ResponseEntity<List<User>> getAllUsers() {
	        return ResponseEntity.ok(userService.getAllUsers());
	    }

	    @PutMapping("/api/users/{id}")
	    public ResponseEntity<User> updateUser(@PathVariable Long id,
	                                           @RequestBody User user) {
	        return ResponseEntity.ok(userService.updateUser(id, user));
	    }

	    @DeleteMapping("/api/users/{id}")
	    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
	        userService.deleteUser(id);
	        return ResponseEntity.ok("User deleted successfully");
	    }
	}


