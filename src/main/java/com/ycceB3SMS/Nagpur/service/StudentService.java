package com.ycceB3SMS.Nagpur.service;

import java.util.List;


import com.ycceB3SMS.Nagpur.entity.Student;

public interface StudentService //model
{
	public List<Student> getAllStudent();
	public Student saveStudent( Student  student);
	public Student getById(int id);//fetch single student
	public void deleteStudentById(int id);
}

/*
 * interface service <<-->> model
why model is interface??
Why is spring MVC, We created interface for model of MVC ..NOT class??

--->>Because ,This follows an imp OOP Principles.
1)Loose coupling.
  Controlling depends on interface ,not implementation.
  
2)Multiple implementation possible
  You can create multiple implementation of same interface.
  
3)Easier Testing 
   Interfaces help during UNIT Testing .
   Interfaces used heavily in Spring Testing.
   
4)Better Architecture.
Spring application commonly follow layerd architecture.

Layer         Interface          Implementation
Service      StudentService       StudentServicesImpl
Repository   JpaRepository        Spring provides implementation

  
5)Spring uses Dependency injection
spring prefers interfaces bcz create  proxy obj dynamically.
means,spring work efficiently with interfaces and proxis.
 * */