package com.ycceB3SMS.Nagpur.service;

import java.util.List;
import com.ycceB3SMS.Nagpur.entity.Student;

public interface StudentService //Model
{
	public List<Student> getAllStudent();
	
	public Student saveStudent(Student student);//insert
	public Student getById(int id);//fetch single student
	

}
//package com.ycceB3SMS.Nagpur.service;
//
//import java.util.List;
//import com.ycceB3SMS.Nagpur.entity.Student;
//
//public interface StudentService//Model
//{
//	public List<Student> getAllStudent();//By default
//	
//	public Student saveStudent(Student student);//insert
//	public Student getById(int id);//fetch single student
//	
//	
//
//}


/*Why is Spring MVC,we created interface for Model of Myc..not class?
 * Because ,This follows an important OOP Principle .
 * 1)Loose Coupling .
 * Controller depends on interface ,not implementation 
 * 
 * 2)Multiple Implementation Possible 
 * 	You can create multiple implementation of same interfaces .
 * 
 * 3)Easier Testing 
 * 	Interfaces help during UNIT Testing 
 * Interfaces used heavily in SPRING TESTING 
 * 
 * 4)Better Architecture
 * spring applications commonly follow layered architecture 
 * 	Layer 				Interface					Implementation
 * 	Service				StudentService				StudentServiceImpl
 * Repository			JPA repository				Spring provides Implementation
 * 
 * 5) Spring uses Dependency Injection 
 * 		Spring prefers interfaces bcz it creates proxy objects dynamically.
 * 		means ,spring works efficiently with interfaces and proxis.
 */

