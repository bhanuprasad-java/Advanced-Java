package com.bhanu.hibernate.p0_practice;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Adhar {

	@Id
	private int id;
	private int adno;
	private String address;

	public Adhar(int id, int adno, String address) {
		super();
		this.id = id;
		this.adno = adno;
		this.address = address;
	}

	public Adhar() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getAdno() {
		return adno;
	}

	public void setAdno(int adno) {
		this.adno = adno;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

}
