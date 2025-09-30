package com.example.Student_LMS_one.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Student_LMS_one.Entity.Student;
import com.example.Student_LMS_one.Service.StudentService;

@RestController
@RequestMapping("/Api")
public class StudentController {

	
	@Autowired
	private StudentService StudentServ;
	
	
	@GetMapping("/GetAllStudent")
	public List<Student> getallstudent()
	{
		return StudentServ.GetAllStudent();
	}
	

	@DeleteMapping("/DeletStudentByid/{id}")
	public boolean deletstudentbyid(@PathVariable int id) {
		
		return StudentServ.DeletStudentByid(id);
	}
	
	@PostMapping("/CreateStudent")
	public boolean createstudent(@RequestBody Student o) {
		
		return StudentServ.CreateStudent(o);
		
	}
	
	
	
	@PutMapping("/UpdateStudent/{id}")
	public boolean updatestudent(@RequestBody Student o, @PathVariable int id) {
		
		return StudentServ.updateStudent(o, id);
	}
	
	
	
	
	
	
	
	
	
}
