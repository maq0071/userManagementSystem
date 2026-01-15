package com.example.usermanagement;

import java.util.List;

import org.springframework.stereotype.Service;

    @Service
	public class UserServiceImpl implements UserService {

	    private final UserRepository userRepository;

	    public UserServiceImpl(UserRepository userRepository) {
	        this.userRepository = userRepository;
	    }

	    @Override
	    public User createUser(User user) {
	        return userRepository.save(user);
	    }

	    @Override
	    public User getUserById(Long id) {
	        return userRepository.findById(id)
	                .orElseThrow(() ->
	                        new UserNotFoundException("User not found with id: " + id));
	    }

	    @Override
	    public List<User> getAllUsers() {
	        return userRepository.findAll();
	    }

	    @Override
	    public User updateUser(Long id, User user) {
	        User existingUser = getUserById(id);

	        existingUser.setName(user.getName());
	        existingUser.setEmail(user.getEmail());
	        existingUser.setRole(user.getRole());

	        return userRepository.save(existingUser);
	    }

	    @Override
	    public void deleteUser(Long id) {
	        User user = getUserById(id);
	        userRepository.delete(user);
	    }
	}


