package com.bhanu.hibernate.p3_onetomany_uni;

import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class FindColumn {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		et.begin();
		
		Company c = em.find(Company.class, 201);
		Employee e = em.find(Employee.class, 102);
		
		if(c != null) {
			System.out.println("COMAPNY NAME : "+c.getName());
		}
		
		System.out.println("---------------------------------------");
		
		
		if(e != null) {
			System.out.println("Employee name : "+e.getName());
		}

		et.commit();
	}
}
