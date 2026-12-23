package com.bhanu.hibernate.p3_onetomany_uni;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import java.util.List;

@Entity
public class Company {

	@Id
	private int id;
	private String name;

	@OneToMany
	private List<Employee> elist;

	public Company(int id, String name, List<Employee> elist) {
		super();
		this.id = id;
		this.name = name;
		this.elist = elist;
	}

	public Company() {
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

	public List<Employee> getElist() {
		return elist;
	}

	public void setElist(List<Employee> elist) {
		this.elist = elist;
	}

}
