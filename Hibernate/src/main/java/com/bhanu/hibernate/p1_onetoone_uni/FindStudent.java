package com.bhanu.hibernate.p1_onetoone_uni;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class FindStudent {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("app"); // To Find the Driver, To Connect With
																					// the DB, To Crate Table and
																					// Columns.
		EntityManager em = emf.createEntityManager(); // To perform CRUD Operations
		EntityTransaction et = em.getTransaction(); // To make Batch Operations.

//		To Maintain Transactions we use 'et'

		et.begin(); // To Start Batch

//		To make CRUD Operations we use 'em'

		Student s = em.find(Student.class, 102);

		if (s != null) {
			System.out.println("Name : " + s.getName());
			System.out.println("COURSE : " + s.getCouse());
		}

//		em.persist(s1); Used to add rows inside table.

		et.commit(); // To End Batch
	}
}
