package com.bhanu.hibernate.p3_onetomany_uni;

import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class CreateColumn {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		Employee e1 = new Employee(101, "Rahul", 5000);
		Employee e2 = new Employee(102, "Ajith", 500);
		Employee e3 = new Employee(103, "Rohith", 5000);

		List<Employee> elist = Arrays.asList(e1, e2, e3);

		Company c = new Company(201, "Wipro", elist);

		et.begin();

		em.persist(e1);
		em.persist(e2);
		em.persist(e3);

		em.persist(c);

		et.commit();
	}
}
