package com.example.demo.serviceimplementation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.models.login;
import com.example.demo.repository.loginrepository;
import com.example.demo.service.loginservice;

import jakarta.transaction.Transactional;
@Service
public  class loginserviceimplementation implements loginservice {
@Autowired
loginrepository repo;
	@Override
	public String add(login L) {
		repo.save(L);
		return "successfully inserted";
	}
	@Transactional
	@Override
	public String delete(String email) {
		repo.deleteByEmail(email);
		return "successfully delete user"+email;
	}

	@Override
	public String update(login L, String email) {
		// TODO Auto-generated method stub
		login l1=repo.findByEmail(email);
		l1.setEmail(L.getEmail());
		l1.setPassword(L.getPassword());
		l1.setAddress(L.getAddress());
		repo.save(l1);

		return "successfully updated";
	}

	@Override
	public login getByemail(String email) {
		// TODO Auto-generated method stub
		return repo.findAllByEmail(email);
	}

	@Override
	public List<login> getall() {
		// TODO Auto-generated method stub
		return  (List<login>) repo.findAll();
	}
	@Override
	public login getemail(String email) {
		// TODO Auto-generated method stub
		return null;
	}

}
