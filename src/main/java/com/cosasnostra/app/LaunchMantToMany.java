package com.cosasnostra.app;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.cosasnostra.model.Courses;
import com.cosasnostra.model.Students;


public class LaunchMantToMany {

	public static void main(String[] args) {
		Configuration cf = new Configuration();
		cf.configure();
		SessionFactory sf = cf.buildSessionFactory();
		Session s = sf.openSession();
//		Transaction t = null;
//		
//		Courses c1 = new Courses();
//		c1.setCourse_name("SpringCourse");
//		Courses c2 = new Courses();
//		c2.setCourse_name("JavaCore");
//		Courses c3 = new Courses();
//		c3.setCourse_name("C++Advance");
//		
//		Set<Courses> set1 = new HashSet<>();
//		set1.add(c1);
//		set1.add(c2);
//		set1.add(c3);
//		
//		Set<Courses> set2 = new HashSet<>();
//		set2.add(c1);
//		set2.add(c3);
//		
//		Students s1 = new Students();
//		s1.setStudent_id(1);
//		s1.setStudent_name("Max");
//		s1.setStudent_city("Berlin");
//		s1.setCourse(set1);
//		Students s2 = new Students();
//		s2.setStudent_id(2);
//		s2.setStudent_name("Charles");
//		s2.setStudent_city("Monte Carlo");
//		s2.setCourse(set2);
		Students ss = s.find(Students.class, 2);
		System.out.println(ss);
		try {
//			t = s.beginTransaction();
//			s.persist(s1);
//			s.persist(s2);
//			t.commit();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally {
			s.close();
			sf.close();
		}
	}

}
