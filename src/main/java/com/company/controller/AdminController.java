package com.company.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.company.entity.Users;
import com.company.service.UsersService;

@RestController
@RequestMapping("/admin")
public class AdminController {
	@Autowired
	UsersService service;

	@PostMapping("/addVendor")
	public Users addVendor(@RequestParam String username, @RequestParam String password, @RequestParam String role) {
		Users us = new Users(username, password, role);
		return service.addUsers(us);
	}

	@GetMapping("/getVendors")
	public List<Users> getVendors() {
		return service.getUsers();
	}

	@GetMapping("/getVendorsById/{id}")
	public Users getVendorsById(@PathVariable int id) {
		return service.getUsersById(id);
	}

	@DeleteMapping("/deleteVendors/{id}")
	public String deleteVendors(@PathVariable int id) {
		service.deleteUsers(id);
		return "Deleted";
	}

	@PutMapping("/updateVendor/{id}")
	public Users updateVendor(
	        @PathVariable int id,
	        @RequestParam String username,
	        @RequestParam String password,
	        @RequestParam String role) {

	    Users updateVendor = new Users(username, password, role);

	    return service.updateUser(id, updateVendor);
	}

}

