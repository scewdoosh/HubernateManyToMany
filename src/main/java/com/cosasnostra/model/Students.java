package com.cosasnostra.model;

import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Students {
	@Id
	private Integer student_id;
	private String student_name;
	private String student_city;
	
	@ManyToMany(cascade = CascadeType.ALL)
	private Set<Courses> course;
	public Integer getStudent_id() {
		return student_id;
	}
	public void setStudent_id(Integer student_id) {
		this.student_id = student_id;
	}
	public String getStudent_name() {
		return student_name;
	}
	public void setStudent_name(String student_name) {
		this.student_name = student_name;
	}
	public Set<Courses> getCourse() {
		return course;
	}
	public void setCourse(Set<Courses> course) {
		this.course = course;
	}
	public String getStudent_city() {
		return student_city;
	}
	public void setStudent_city(String student_city) {
		this.student_city = student_city;
	}
	@Override
	public String toString() {
		return "Stuedents [student_id=" + student_id + ", student_name=" + student_name + ", student_city="
				+ student_city + ", course=" + course + "]";
	}
	
	
}
