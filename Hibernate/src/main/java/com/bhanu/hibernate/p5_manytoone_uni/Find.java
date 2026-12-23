package com.bhanu.hibernate.p5_manytoone_uni;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Find {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		
			Bank b = em.find(Bank.class, 101);
			Customer c = em.find(Customer.class, 201);
			
			if(b != null) {
				System.out.println("Bank Name : "+b.getName());
			}
			
			System.out.println("---------------------------------");
			
			if(c != null) {
				System.out.println("Customer Name : "+c.getName());
			}
		et.commit();
	}
}
