package com.bhanu.hibernate.p1_onetoone_uni;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Student {

	@Id
	private int id;
	private String name;
	private int age;
	private String couse;

	public void setCouse(String couse) {
		this.couse = couse;
	}

	public Student() {
		super();
	}

	public Student(int id, String name, int age, String couse) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.couse = couse;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public String getCouse() {
		return couse;
	}

}
