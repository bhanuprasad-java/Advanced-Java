package com.bhanu.hibernate.p0_practice;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class FindCitizenAdhar {

	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		et.begin();

		Adhar a = em.find(Adhar.class, 101);
		Citizen c = em.find(Citizen.class, 201);

		if (c != null) {
			System.out.println("Citizen ID : " + c.getId());
			System.out.println("Citizen Age : " + c.getAge());
			System.out.println("Citizen Name : " + c.getName());
			System.out.println("Citizen Adher : " + c.getAd());
		}

		System.out.println("-----------------------------------------------");

		if (a != null) {
			System.out.println("Adhar ID :" + a.getId());
			System.out.println("Adhar Adno :" + a.getAdno());
			System.out.println("Adhar Adaddress :" + a.getAddress());
		} else {
			System.out.println("Ahadr Is not Pressent.");
		}

		System.out.println("-----------------------------------------------");
		et.commit();
	}

}
