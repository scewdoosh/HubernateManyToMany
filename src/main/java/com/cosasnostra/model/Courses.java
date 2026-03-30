package com.cosasnostra.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Courses {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer course_id;
	private String course_name;
	public Integer getCourse_id() {
		return course_id;
	}
	public void setCourse_id(Integer course_id) {
		this.course_id = course_id;
	}
	public String getCourse_name() {
		return course_name;
	}
	public void setCourse_name(String course_name) {
		this.course_name = course_name;
	}
	@Override
	public String toString() {
		return "Courses [course_id=" + course_id + ", course_name=" + course_name + "]";
	}
	
	
}
