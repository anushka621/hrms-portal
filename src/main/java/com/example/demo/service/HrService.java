package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.CreatePost;
import com.example.demo.entity.Employee;
import com.example.demo.reposetory.CreatePostRepo;
import com.example.demo.reposetory.EmployeeRepo;

@Service
public class HrService {

	@Autowired
	private EmployeeRepo employeeRepo;
	@Autowired
	 private CreatePostRepo createPostRepo;
	
	 public Employee addEmployee(Employee employee) {
		Employee save= employeeRepo.save(employee);
		return save;
	 }
	 public List<Employee> getAllEmployee(){
		 List<Employee> findAll = employeeRepo.findAll();
		 return findAll;
	 }
	public List<Employee> getAllEmployee() {
		// TODO Auto-generated method stub
		return null;
	}
	public CreatePost addPost(CreatePost createPost) {
		CreatePost save=createPostRepo.save(createPost);
		return save;
	
}}
