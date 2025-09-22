package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import dto.Hospital;

public class HospitalDao {
	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("srinu");

	public Hospital saveHospital(Hospital hospital) {
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();

		if (hospital != null) {
			entityTransaction.begin();
			entityManager.persist(hospital);
			entityTransaction.commit();
			return hospital;
		}
		return null;

	}

	public Hospital updateHospital(Hospital hospital) {
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();

		Hospital hospital1 = entityManager.find(Hospital.class, hospital.getId());
		if (hospital1 != null) {
			entityTransaction.begin();
			entityManager.merge(hospital);
			entityTransaction.commit();
			return hospital;
		}
		return null;

	}

	public Hospital removeHospital(int id) {
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		Hospital hospital1 = entityManager.find(Hospital.class, id);
		if (hospital1 != null) {
			entityTransaction.begin();
			entityManager.remove(hospital1);
			entityTransaction.commit();
			return hospital1;

		}
		return null;
	}

	public Hospital editHospital(int id) {
		EntityManager entityManager = entityManagerFactory.createEntityManager();

		return entityManager.find(Hospital.class, id);

	}

	public List<Hospital> getAllHospital() {
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		Query query = entityManager.createQuery("select h from Hospital h");
		return query.getResultList();
	}
}
