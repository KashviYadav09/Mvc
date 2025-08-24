package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Student {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer sid;
	private Integer roll;
	private String name;
	private String email;
	private String password;
	public Student(Integer roll, String name, String email, String password) {
		super();
		this.roll = roll;
		this.name = name;
		this.email = email;
		this.password = password;
	}
	
	
}
