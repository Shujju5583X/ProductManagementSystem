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

	@Autowired
	MailService serv;

	private BCryptPasswordEncoder pwdEncoder = new BCryptPasswordEncoder();

	public Users addUsers(Users us) {
		us.setPassword(pwdEncoder.encode(us.getPassword()));
		repo.save(us);
		serv.mailsend(us.getEmail(), us.getUsername(), us.getRole());
		return us;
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

	public Users updateUser(int id, Users updateUser) {
		Users us = repo.findById(id).orElse(null);
		us.setUsername(updateUser.getUsername());
		us.setPassword(pwdEncoder.encode(updateUser.getPassword()));
		us.setEmail(updateUser.getEmail());
		repo.save(us);
		serv.updatemailsend(us.getEmail(), us.getUsername(), us.getRole());
		return us;
	}

}
