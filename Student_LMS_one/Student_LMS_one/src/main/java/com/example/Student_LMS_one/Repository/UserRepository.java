package com.example.Student_LMS_one.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Student_LMS_one.Entity.NewUser;

@Repository
public interface UserRepository extends JpaRepository<NewUser, Integer> {

	
	public NewUser findByUsername(String username);
	
	
	

}
