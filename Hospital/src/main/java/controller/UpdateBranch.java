package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dto.Branch;
import service.BranchService;

public class UpdateBranch extends HttpServlet {
	Branch branch = new Branch();
	BranchService branchService = new BranchService();

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = Integer.parseInt("id");
		String name = req.getParameter("name");
		String website = req.getParameter("website");
		long phone = Long.parseLong(req.getParameter("phone"));
		branch.setId(id);
		branch.setName(name);
		branch.setPhone(phone);
		branch.setWebsite(website);
		Branch branch1=branchService.updateBranch(branch);
		if (branch1 !=null) {
			RequestDispatcher dispatcher=req.getRequestDispatcher("hospitalhome.jsp");
			dispatcher.forward(req, resp);
		}
		else {
			RequestDispatcher dispatcher=req.getRequestDispatcher("updatebranch.jsp");
			dispatcher.forward(req, resp);
		}
		

	}

}
