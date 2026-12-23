package com.bhanu.hibernate.p2_onetoone_by;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class PanCard {

	@Id
	private int id;
	private int pan_no;

	@OneToOne
	private Person per;

	public PanCard(int id, int pan_no, Person per) {
		super();
		this.id = id;
		this.pan_no = pan_no;
		this.per = per;
	}

	public PanCard() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getPan_no() {
		return pan_no;
	}

	public void setPan_no(int pan_no) {
		this.pan_no = pan_no;
	}

	public Person getPer() {
		return per;
	}

	public void setPer(Person per) {
		this.per = per;
	}

}
