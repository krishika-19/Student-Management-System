package com.ycceB3SMS.Nagpur.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.ycceB3SMS.Nagpur.entity.Student;
import com.ycceB3SMS.Nagpur.service.StudentService;

@org.springframework.stereotype.Controller
public class Controller 
{
	@GetMapping("/students/delete/{id}")
	public String deleteStudent(@PathVariable int id)
	{
	    service.deleteStudentById(id);
	    return "redirect:/students";
	}	
	
    @PostMapping("/students/edit/{id}")
    public String updateStudent(@PathVariable int id, @ModelAttribute("student") Student student)
    {
        Student existingStudent = service.getById(id);

        existingStudent.setFirstName(student.getFirstName());
        existingStudent.setLastName(student.getLastName());
        existingStudent.setEmail(student.getEmail());

        // already existing method
        service.saveStudent(existingStudent);

        return "redirect:/students";
    }


    @GetMapping("/students/edit/{id}")
    public String editStudentForm(@PathVariable int id, Model model)
    {
        model.addAttribute("student", service.getById(id));

        return "edit-student";
    }


    @PostMapping("/students")
    // db pr student ka data save krna
    public String saveStudent(@ModelAttribute("student") Student student)
    {
        service.saveStudent(student);

        return "redirect:/students";
    }


    @GetMapping("students/new")
    public String createStudentForm(Model model)
    {
        // to hold the student obj
        Student student = new Student();

        model.addAttribute("student", student);

        return "create-student";
        // this is the html page
    }


    @Autowired
    StudentService service;


    @GetMapping("/students")
    public String getAllStudent(Model model)
    {
        model.addAttribute("students", service.getAllStudent());

        return "students"; // students.html page.
    }


    @GetMapping("/home")
    public String home()
    {
        // This is not home message.
        // This is HTML VIEW PAGE i.e --> home.html

        return "home";
    }
}

/*
 * @org.springframework.stereotype.Controller
--->Used for to handle the request which is coming from server.
 *But this is not able to handle REST API .....for that we have Rest Controller


@GetMapping --->> It is commonly used in spring boot to handle 
                  HTTP GET Request in web application and REST APIs.
             ---->> @GetMapping is used to map a URL  to a method for handling GET requests.
             GET request meaning :->Requesting/fetching data
                                 from the server.

 ## HTTP MethodComparison.
 
 Annotation                              HTTP Method use
 1)GetMapping      GET                --->Fetch Data
 2)PostMapping     POST               --->Insert Data
 3)PutMapping      PUT                --->UpdateData
 4)DeleteMapping   Delete             --->Delete  Data
 * */