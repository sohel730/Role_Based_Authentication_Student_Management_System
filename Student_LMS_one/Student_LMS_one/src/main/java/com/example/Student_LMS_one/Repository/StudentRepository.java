package com.example.Student_LMS_one.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Student_LMS_one.Entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>
{
 }
