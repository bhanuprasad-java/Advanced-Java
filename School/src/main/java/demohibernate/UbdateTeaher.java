package demohibernate;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UbdateTeaher {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("app");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		et.begin();

		Teacher t = em.find(Teacher.class, 102);

		if (t != null) {
			t.setAge(32);
			t.setSal(14500);
		} else {
			System.out.println("THE ID IS NOT PRESENT IN THIS TABLE.");
		}

		et.commit();
	}
}
