package com.HibernatePrograms.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {
	
	@Id
     int Id;
     
	@Column
     String name;
	
	@Column
	int age;
     
	@Column
     String email;
	
	

	 public int getId() {
		 return Id;
	 }

	 public void setId(int id) {
		 this.Id = id;
	 }

	 public String getName() {
		 return name;
	 }

	 public void setName(String name) {
		 this.name = name;
	 }
	 
	 public int getAge() {
		return age;
	}

	 public void setAge(int age) {
		 this.age = age;
	 }

	 public String getEmail() {
		 return email;
	 }

	 public void setEmail(String email) {
		 this.email = email;
	 }

	 @Override
	 public String toString() {
		return "Employee [id=" + Id + ", name=" + name + ", email=" + email + "]";
	 }
     
     
}
