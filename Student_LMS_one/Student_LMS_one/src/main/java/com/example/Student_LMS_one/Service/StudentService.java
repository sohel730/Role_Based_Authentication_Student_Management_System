package com.example.Student_LMS_one.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Student_LMS_one.Entity.Course;
import com.example.Student_LMS_one.Entity.Student;
import com.example.Student_LMS_one.Entity.Teacher;
import com.example.Student_LMS_one.Repository.CourseRepository;
import com.example.Student_LMS_one.Repository.StudentRepository;

import jakarta.transaction.Transactional;

@Service
public class StudentService {

  

	
	@Autowired
	private StudentRepository StudentRpo;


   
	
	
	// Get all student
	
	public List<Student> GetAllStudent(){
		
		return StudentRpo.findAll();
		
	}
	
	// Delet student by id
	
	public Boolean DeletStudentByid(int id) {
		
		boolean status;
		
		try {
			
			StudentRpo.deleteById(id);
			status=true;
			
		}
		catch(Exception e) {
			
			e.printStackTrace();
			status=false;
		}
		
		
		return status;
		
		
}
	
	// create Student
	
	@Transactional
	public Boolean CreateStudent(Student o)
	{
		boolean status;
		
		try {
			
			if(o!=null) {
				
				
				if(o.getCourse()!=null) {
					
					for(Course c:o.getCourse()) {
						
						c.setStudent(o);
					}
					
					
				}
				
				if(o.getTeacher()!=null) {
					
					for(Teacher t:o.getTeacher()) {
						
						t.setStudent(o);
					}
					
					
				}
				
				
			}
			
			
		 StudentRpo.save(o);
		 status=true;
			
			
		}
		catch(Exception e) {
			e.printStackTrace();
			status=false;
		}
		
		return status;
		
	}
	
	
	// Update Student
	
	@Transactional
	public boolean updateStudent(Student o, int id) {
	    boolean status;
	    try {
	        Student exto = StudentRpo.findById(id).orElse(null);

	        if (exto != null) {
	            exto.setName(o.getName());
	            exto.setEmail(o.getEmail());
	            exto.setPassword(o.getPassword());

	            // update courses
	            exto.getCourse().clear();
	            if (o.getCourse() != null) {
	                for (Course c : o.getCourse()) {
	                    c.setStudent(exto);
	                    exto.getCourse().add(c);   // ✅ add into same reference
	                }
	            }

	            // update teachers
	            exto.getTeacher().clear();
	            if (o.getTeacher() != null) {
	                for (Teacher t : o.getTeacher()) {
	                    t.setStudent(exto);
	                    exto.getTeacher().add(t);  // ✅ add into same reference
	                }
	            }

	            StudentRpo.save(exto);
	            status = true;
	        } else {
	            status = false;
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	        status = false;
	    }
	    return status;
	}

	
}
