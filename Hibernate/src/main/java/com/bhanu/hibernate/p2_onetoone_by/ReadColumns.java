package com.bhanu.hibernate.p2_onetoone_by;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class ReadColumns {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		
		PanCard pan = em.find(PanCard.class, 201);
		Person per = em.find(Person.class, 101);
		
		if(pan != null) {
			System.out.println("PAN ID :" +pan.getId());
			System.out.println("PAN NUMBER :" +pan.getPan_no());
			System.out.println("PAN PER :" +pan.getPer());
		}
		
		System.out.println("-------------------------------------------");
		
		if(per != null) {
			System.out.println("PERSON ID :" +per.getId());
			System.out.println("PERSON NAME :" +per.getName());
			System.out.println("PERSON AGE :" +per.getAge());
			System.out.println("PERSON PAN :" +per.getPan());
		}
		et.commit();
	}
}
