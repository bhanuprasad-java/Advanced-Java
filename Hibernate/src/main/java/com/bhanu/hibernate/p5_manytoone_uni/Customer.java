package com.bhanu.hibernate.p5_manytoone_uni;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Customer {

	@Id
	private int id;
	private String name;

	@ManyToOne
	private Bank bank;

	public Customer(int id, String name, Bank bank) {
		super();
		this.id = id;
		this.name = name;
		this.bank = bank;
	}

	public Customer() {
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

	public Bank getBank() {
		return bank;
	}

	public void setBank(Bank bank) {
		this.bank = bank;
	}

}
