package com.bhanu.hibernate.p5_manytoone_uni;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class CreateColumn {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Bank b = new Bank(101, "Axis","HYD");
		Customer c1 = new Customer(201,"Nagaraj",b);
		Customer c2 = new Customer(202,"Rajkumar",b);
		Customer c3 = new Customer(203,"Karthik",b);
		
		et.begin();
		
		em.persist(b);
		em.persist(c1);
		em.persist(c2);
		em.persist(c3);
		
		et.commit();
	}
}
