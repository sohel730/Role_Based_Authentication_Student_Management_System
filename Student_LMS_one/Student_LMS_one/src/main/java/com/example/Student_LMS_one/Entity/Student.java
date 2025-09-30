package com.example.Student_LMS_one.Entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="student")
public class Student {
	
	

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="id")
	private int id;
	
	
	@Column(name="name")
	private String name;
	
	@Column(name="email")
	private String email;
	
	@Column(name="password")
	private String password;
	
	
	@OneToMany(mappedBy="student",cascade = CascadeType.ALL ,orphanRemoval=true)
	private List<Course> course;
	
	
	@OneToMany(mappedBy="student" ,cascade = CascadeType.ALL ,orphanRemoval=true)
	private List<Teacher> teacher;
	

}
