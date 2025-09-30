package com.example.Student_LMS_one.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.Student_LMS_one.Entity.NewUser;
import com.example.Student_LMS_one.Repository.UserRepository;

@Service 
public class UserService {

	
	@Autowired
	private UserRepository UserRpo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	
	public boolean CreateUser(NewUser o)
	{
		
		boolean status;
		
		
		
		try {
			
			String passwordEncoded=passwordEncoder.encode(o.getPassword());
			o.setPassword(passwordEncoded);
			UserRpo.save(o);
			status=true;
			
			
		}
		catch(Exception e) {
			
			e.printStackTrace();
			status=false;
			
			
		}
		
		return status;
		
	}
	
	
	
	public NewUser GetUserByid(int id)
	{
	   return UserRpo.findById(id).orElse(null);
	}
}
