package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import dto.Branch;
import dto.Hospital;

public class BranchDao {
	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("srinu");

	public Branch saveBranch(Branch branch) {
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();

		if (branch != null) {
			entityTransaction.begin();
			entityManager.persist(branch);
			entityTransaction.commit();
			return branch;
		}
		return null;

	}

	public Branch updatebBranch(Branch branch) {
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();

		Branch branch1 = entityManager.find(Branch.class, branch.getId());
		if (branch1 != null) {
			entityTransaction.begin();
			entityManager.merge(branch);
			entityTransaction.commit();
			return branch;
		}
		return null;

	}

	public Branch removeBranch(int id) {
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction entityTransaction = entityManager.getTransaction();
		Branch branch = entityManager.find(Branch.class, id);
		if (branch != null) {
			entityTransaction.begin();
			entityManager.remove(branch);
			entityTransaction.commit();
			return branch;

		}
		return null;
	}

	public Branch editBranch(int id) {
		EntityManager entityManager = entityManagerFactory.createEntityManager();

		return entityManager.find(Branch.class, id);

	}

	public List<Branch> getAllBranch() {
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		Query query = entityManager.createQuery("select h from Branch h");
		return query.getResultList();
	}
}
