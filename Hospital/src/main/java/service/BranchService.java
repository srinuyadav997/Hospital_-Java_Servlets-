package service;

import dao.BranchDao;

import dto.Branch;

public class BranchService {
	BranchDao branchDao = new BranchDao();

	public Branch saveBranch(Branch branch) {
		return branchDao.saveBranch(branch);
	}

	public Branch updateBranch(Branch branch) {
		return branchDao.updatebBranch(branch);

	}

	public Branch removeBranch(int id) {
		return branchDao.removeBranch(id);

	}

	public Branch getBranchById(int id) {
		return branchDao.editBranch(id);
	}
}
