package com.example.demo.service;

import java.util.List;

import com.example.demo.models.login;

public interface loginservice {
public String add(login L);
public String  delete(String email);
public String update(login L , String email);
public login getByemail(String email);
public List<login> getall();
public login getemail(String email);



}
