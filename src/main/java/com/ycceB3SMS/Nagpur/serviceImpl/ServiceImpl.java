//package com.ycceB3SMS.Nagpur.serviceimpl;
package com.ycceB3SMS.Nagpur.serviceImpl;


import java.util.List;

//This imports is used in spring framework & spring boot for dependency injection (DI)
//It imports the @Autowired annotations.
//What is the work of the @Autowired ?
//--> @Autowired is used to automatically inject an object(bean) into another class.
//meaning => Spring automatically creates and provides the required object 
//What happens internally?
//==> Spring,
//       1) Creates Object of StudentService
//       2) Stores it in Spring Container.
//       3) Automatically inject it into the container
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ycceB3SMS.Nagpur.entity.Student;
import com.ycceB3SMS.Nagpur.repository.StudentRepository;
import com.ycceB3SMS.Nagpur.service.StudentService;

@Service
public class ServiceImpl implements StudentService
{
	@Autowired
	StudentRepository studentRepo;

	@Override
	public List<Student> getAllStudent()
	{
	    List<Student> list = studentRepo.findAll();

	    System.out.println("Records = " + list.size());

	    for(Student s : list)
	    {
	        System.out.println(s.getFirstName());
	    }

	    return list;
	}

	@Override
	public Student saveStudent(Student student) {
		// TODO Auto-generated method stub
		return studentRepo.save(student);
	}

	@Override
	public Student getById(int id) {
		// TODO Auto-generated method stub
		return studentRepo.findById(id).get();
	}

	@Override
	public void deleteStudentById(int id) {
		// TODO Auto-generated method stub
	    studentRepo.deleteById(id);
	}
}
