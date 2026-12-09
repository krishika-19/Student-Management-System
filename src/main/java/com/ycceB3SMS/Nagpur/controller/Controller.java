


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
public class Controller {
    
	@PostMapping("/students/edit/{id}")
	public String updateStudent(@PathVariable int id,@ModelAttribute("student") Student student) {
		Student existingStudent=service.getById(id);
		
		existingStudent.setFirstName(student.getFirstName());
		existingStudent.setLastName(student.getLastName());
		existingStudent.setEmail(student.getEmail());
		
		//Already existing method.
		service.saveStudent(existingStudent);
		return "redirect:/students";
	}
	
	@GetMapping("/students/edit/{id}")
	public String editStudentForm(@PathVariable int id, Model model)
	{
		model.addAttribute("student",service.getById(id));
		return "edit-student";
	}
	
	@PostMapping("/students")
	public String saveStudent(@ModelAttribute("student") Student student) {
		service.saveStudent(student);
		return "redirect:/students";
	}
	
	@GetMapping("students/new")
	public String createStudentFrom(Model model)
	{
		//To hold the Student Objects
		Student student=new Student();
		model.addAttribute("student",student);
		return "create-student";
		//This is the html page.
	}
	
	@Autowired
	StudentService service;
	
	@GetMapping("/students")
	public String getAllStudent(Model model) {
		
		model.addAttribute("students",service.getAllStudent());
		return "students"; //Students.html page
	}
	@GetMapping("/home")
	public String home() {
		//This is not a home message,its a HTML view page that is 'home.html'.
		return "home";
	}
}

/*
* @org.springframework.stereotype.Controller
* --> Used to handle the request which comes from the server
*     * But this is not able to handle REST API, For that we need REST Controller.
*     
* @GetMapping --> It is commonly used in spring boot to handle HTTP GET request in web applications and REST APIs.
*             --> Get mapping is used to man an URL to a method for handling GET requests.
*             
*                 GET request means requesting/fetching data from the server.
*                 
* ## HTTP Method Comparison.
* 
*     Annotation                     HTTP Method Use           
*   1) GETMapping     GET     -->     Fetch Data
*   2) POSTMapping    POST    -->     Insert Data
*   3) PUTMapping     PUT     -->     Update Data
*   4) DeleteMapping  DELETE  -->     Delete Data
*   
*   
*/



//package com.ycceB3SMS.Nagpur.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.ModelAttribute;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//
//import com.ycceB3SMS.Nagpur.entity.Student;
//import com.ycceB3SMS.Nagpur.service.StudentService;
//
//@org.springframework.stereotype.Controller
//public class Controller 
//{
//	
//	@PostMapping("/students/edit/{id}")
//	
//	public String updateStudent(@PathVariable int id,@ModelAttribute("students")Student student) {
//		Student existingStudent=service.getById(id);
//		existingStudent.setFirstName(student.getFirstName());
//		existingStudent.setLastName(student.getLastName());
//		existingStudent.setEmail(student.getEmail());
//		
//		//already existing method
//		service.saveStudent(existingStudent);
//
//		return "redirect:/students";
//		
//	}
//	@GetMapping("/students/edit{id}")
//	public String editStudentForm(@PathVariable int id,Model model ) {
//		model.addAttribute("student",service.getById(id));
//		return "edit-student";
//	}
//	
//	@PostMapping("/students")
//	public String saveStudent(@ModelAttribute("student") Student student ) {
//		service.saveStudent(student);
//		return "redirect:/students";
//		
//	}
//	
//	@GetMapping("students/new")
//	public String createStudentForm(Model model)
//	{
//		//to hold the student obj
//		Student student = new Student();
//		model.addAttribute("student",student);
//		return "create-student";
//		//this is the html page
//	}
//	
//	@Autowired
//	StudentService service;
//	
//	@GetMapping("/students")
//	public String getAllStudent(Model model)
//	{
//	    model.addAttribute("students",service.getAllStudent());
//		return "students";//studetns.html page.
//	}
//	@GetMapping("/home")
//	public String home()
//	{
//		//This is not home message.
//		//This is HTML VIEW PAGE i.e --> home.html
//		return "home";
//	}
//}


/*@org.springframework.stereotype.Controller
 * -->Used to handle the request  which is coming from server
 * but  this is not able to handle REST API ........for that we have to RestController
 * 
 * @Getmapping --> It is commonly used in spring boot to handle HTTP get request in web application 
 * 					and REST APIs
 * 		--> GetMapping is used to map a URL to a method for handling get requests
 * 			Get request meaning :-> Requesting /Fetching data from the server .
 * 
 * ##HTTP Method Comparison 
 * 
 * 		Annotation            			 HTTP Method use 
 * 1)GetMapping 		GET				-->Fetch Data
 * 2)POSTMapping		POST			-->Insert Data
 * 3)PUTMapping			PUT			    --> Update Data
 * 4)DeleteMapping 		DELETE			--> Delete	Data
 */
 