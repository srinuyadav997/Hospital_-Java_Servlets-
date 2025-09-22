package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import dto.Address;

public class AddressDao {
	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("srinu");

	public Address saveAddress(Address address) {
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();

		if (address != null) {
			entityTransaction.begin();
			entityManager.persist(address);
			entityTransaction.commit();
			return address;
		}
		return null;

	}

	public Address updateAddress(Address address) {
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();

		Address address2 = entityManager.find(Address.class, address.getId());
		if (address2 != null) {
			entityTransaction.begin();
			entityManager.merge(address);
			entityTransaction.commit();
			return address;
		}
		return null;

	}

	public Address removeAddress(int id) {
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		Address address1 = entityManager.find(Address.class, id);
		if (address1 != null) {
			entityTransaction.begin();
			entityManager.remove(address1);
			entityTransaction.commit();
			return address1;

		}
		return null;
	}

	public Address editAddress(int id) {
		EntityManager entityManager = entityManagerFactory.createEntityManager();

		return entityManager.find(Address.class, id);

	}

	public List<Address> getAllAddress() {
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		Query query = entityManager.createQuery("select h from Address h");
		return query.getResultList();
	}

}
