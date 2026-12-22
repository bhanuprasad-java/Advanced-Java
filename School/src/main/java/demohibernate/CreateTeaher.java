package demohibernate;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class CreateTeaher {

	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		Teacher t2 = new Teacher(102, "Rahul", 30, 13000, "WebTech");

		et.begin();

		em.persist(t2);

		et.commit();
	}
}
