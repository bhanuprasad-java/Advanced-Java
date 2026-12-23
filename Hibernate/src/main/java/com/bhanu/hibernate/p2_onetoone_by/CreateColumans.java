package com.bhanu.hibernate.p2_onetoone_by;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class CreateColumans {

	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		Person per = new Person(101, "Sai", 23, null);
		PanCard pan = new PanCard(201, 122488, per);

		per.setPan(pan);

		et.begin();

		em.persist(per);
		em.persist(pan);

		et.commit();
	}
}
