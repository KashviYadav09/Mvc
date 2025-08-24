package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ExamRecords {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer recid;
	private String examtype;
	private String examdate;
	private Integer marks;
	@ManyToOne
	@JoinColumn(name = "student")
	private Student student;
	public ExamRecords(String examtype, String examdate, Integer marks, Student student) {
		super();
		this.examtype = examtype;
		this.examdate = examdate;
		this.marks = marks;
		this.student = student;
	}
	
	
	
}
