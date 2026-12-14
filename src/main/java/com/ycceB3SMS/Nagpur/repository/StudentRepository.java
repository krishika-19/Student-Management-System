package com.ycceB3SMS.Nagpur.repository;

//These imports are used spring data JPA and Spring boot for 
//creating the repository layer.
//Repositories are used to perform database operation like,
//-->save(),update(), delete(),fetch data(),without writing sql queires.
//JpaRepository<Student, Integer>|Student--->Entity class
//                                 Integer--->datatypes of primary key(id).

// Method                 Used
//save()          ----->>Insert /Update data
//findAll()       ----->>Fetch all records
//findById        ----->> fetch records byid
//deleteById      ----->>Delete specific records
//count()         ----->>count records


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ycceB3SMS.Nagpur.entity.Student;


//Interface --> JPARepository
@Repository //this class handles db operations
public interface StudentRepository  extends JpaRepository<Student, Integer>
{

}