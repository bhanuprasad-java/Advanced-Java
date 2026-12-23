package com.bhanu.hibernate.p0_practice;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Citizen {

	@Id
	private int id;
	private String name;
	private int age;

	@OneToOne
	private Adhar ad;

	public Citizen(int id, String name, int age, Adhar ad) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.ad = ad;
	}

	public Citizen() {
		super();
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

	public Adhar getAd() {
		return ad;
	}

	public void setAd(Adhar ad) {
		this.ad = ad;
	}

}
