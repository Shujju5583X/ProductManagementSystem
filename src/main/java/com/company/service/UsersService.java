package com.company.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.company.entity.Users;
import com.company.repository.UsersRepository;

@Service
public class UsersService {
	@Autowired
	UsersRepository repo;

	private BCryptPasswordEncoder pwdEncoder = new BCryptPasswordEncoder();

	public Users addUsers(Users us) {
		us.setPassword(pwdEncoder.encode(us.getPassword()));
		return repo.save(us);
	}

	public List<Users> getUsers() {
		return repo.findAll();
	}

	public Users getUsersById(int id) {
		return repo.findById(id).orElse(null);
	}
	
	public Users getUsersByName(String username) {
		return repo.findByUsername(username);
	}

	public void deleteUsers(int id) {
		repo.deleteById(id);
	}

	public Users updateUser(int id,Users updateUser) {
		Users us = repo.findById(id).orElse(null);
		us.setUsername(updateUser.getUsername());
		us.setPassword(pwdEncoder.encode(updateUser.getPassword()));
		us.setRole(updateUser.getRole());
		return repo.save(us);
	}

}
