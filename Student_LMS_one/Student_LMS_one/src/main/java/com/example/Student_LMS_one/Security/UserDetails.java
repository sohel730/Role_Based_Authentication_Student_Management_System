package com.example.Student_LMS_one.Security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.Student_LMS_one.Entity.NewUser;
import com.example.Student_LMS_one.Repository.UserRepository;

@Service
public class UserDetails implements UserDetailsService {
	
	@Autowired
	private   UserRepository UserRpo;

	@Override
	public org.springframework.security.core.userdetails.UserDetails loadUserByUsername(String username)
			throws UsernameNotFoundException {
				
		NewUser o=UserRpo.findByUsername(username);
		
		
		
		
		
		return org.springframework.security.core.userdetails.User
				.withUsername(o.getUsername())
		        .password(o.getPassword())
		        .roles(o.getRole())
                .build();		        
				
		
		
		
	}

	
	
}
