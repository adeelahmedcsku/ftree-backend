package com.nisum.familyTree.service;

import com.nisum.familyTree.model.User;
import com.nisum.familyTree.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("userService")
public class UserService {

	private UserRepository userRepository;

	@Autowired
	public UserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}
	
	public User findByUserName(String userName) {
		return userRepository.findByUserName(userName);
	}
	public User findByEmail(String email) {
		return  userRepository.findByEmail(email);
	}

	public User findByConfirmationToken(String confirmationToken) {
		return userRepository.findByConfirmationToken(confirmationToken);
	}
	
	public void saveUser(User user) {
		userRepository.save(user);
	}

	public void saveUserList(List<User> users) {
		userRepository.save(users);
	}

	public User findAdminUser(){
		return userRepository.findTopByOrderByIdAsc();
	}

	public List<User> findAllUsers(){
		return userRepository.findAllUsers();
	}

	public User findOne(Long id){
		return userRepository.findOne(id);
	}

	public void deleteUser(Long id){
		userRepository.delete(id);

	}
}