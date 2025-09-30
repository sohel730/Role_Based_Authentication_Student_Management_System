package com.example.Student_LMS_one.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Student_LMS_one.Entity.NewUser;
import com.example.Student_LMS_one.Service.UserService;

@RestController
@RequestMapping("/Api")
public class UserController {

	@Autowired
	private UserService UserServ;
	
	
	@PostMapping("/CreateUser")
	public boolean createuser(@RequestBody NewUser o)
	{
		
		return UserServ.CreateUser(o);
		
	}
	
   
	@GetMapping("/GetUser/{id}")
	public NewUser getuserbyid(@PathVariable int id) {
		
		return UserServ.GetUserByid(id);
		
	}



}
