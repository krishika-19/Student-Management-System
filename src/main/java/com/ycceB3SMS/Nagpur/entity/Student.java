package com.ycceB3SMS.Nagpur.entity;


//configure table column.
import jakarta.persistence.Column;
//Entity -->Mark class as databased entity.
import jakarta.persistence.Entity;
//Auto-generats ID
import jakarta.persistence.GeneratedValue;
//Defines ID generation
import jakarta.persistence.GenerationType;
//Defines ID Generation strategy.
// GenerationType specifies HOW IDs should be generated
//Common type,
//Auto -->hibernate choose strategy
//Identity -->Auto Increment
//SEQUENCE -->Uses database sequence
//Table -->Uses seperates table for IDs.
import jakarta.persistence.Id;
//Defines Primary key.
import jakarta.persistence.Table;
//Specified table name.

@Entity
@Table(name="students")

public class Student {
	
	@Id	
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int id;
	@Column(name="first_name")
	private String firstName;
	@Column(name="last_name")
	private String lastName;
	private String email;
	
	
	public Student(int id, String firstName, String lastName, String email) {
		super();
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}
	
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}


}