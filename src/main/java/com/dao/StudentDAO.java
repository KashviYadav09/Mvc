package com.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.entity.Student;
import com.util.SessionBuilder;

@Component
public class StudentDAO {
	@Autowired
	public SessionBuilder sb;
	
	
	public void save(Student ob) {
		Session session=sb.getSession();
		session.save(ob);
		session.beginTransaction().commit();
		System.out.println("Student Added Successfully....");
	}
	
	public Student get(int sid) {
		Session session=sb.getSession();
		Student std=session.get(Student.class, sid);
		if(std!=null)
			return std;
		else
			return null;
	}
	
	public List<Student> getList(){
		Session session=sb.getSession();
		Query<Student> qry= session.createQuery("from student");
		return qry.list();
	}
	
	
	
}
