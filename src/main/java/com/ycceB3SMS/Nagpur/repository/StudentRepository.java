package com.ycceB3SMS.Nagpur.repository;

//These imports are used in spring data JPA & spring  boot for creating repository layer.
//Repository are used to perform database operation like ,
//-->save(),update(),delete(),fetch data(),without writing SQL queries .
//JPARepository<Student,Integer > Student -->Entity class 
//								  Integer -->data type of primary key (id).
//Method 			Use
//save()		-->Insert/Update data
//findAll()		-->Fetch all records 
//findById()	-->Fetch records by ID 
//deleteById	-->Delete specific record
//count()		-->Count records
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ycceB3SMS.Nagpur.entity.Student;

//Interface --> JPA repository 
@Repository//this class handles database operations 
public interface StudentRepository extends JpaRepository<Student, Integer >{
	

}
