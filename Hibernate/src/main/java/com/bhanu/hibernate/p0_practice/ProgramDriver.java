package com.bhanu.hibernate.p0_practice;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class ProgramDriver {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		Adhar a = new Adhar(101, 255355, "HY");
		Citizen c = new Citizen(201, "sai", 21, a);

		et.begin();

		em.persist(a);
		em.persist(c);

		et.commit();

	}
}
