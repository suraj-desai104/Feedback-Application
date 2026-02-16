package com.feedback.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedback.model.User;
import com.feedback.repository.UserRepository;

@Service
public class UserServices {

	@Autowired
	private UserRepository userRepository;

	
	public List<User> getAlluser(){
		return userRepository.findAll();
	}
	
	public User RegisterUser(User user) {
		return userRepository.save(user);
		
	}
	
	public User getUserbyId(Integer id) {
		return userRepository.findById(id).orElseThrow();
	}
	
	public void deleteuser(Integer id) {
		userRepository.deleteById(id);
	}

}
