package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import dto.Branch;
import service.BranchService;
@WebServlet("/createbranch")
public class CreateBranch extends HttpServlet {
	Branch branch = new Branch();
	BranchService branchService = new BranchService();

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name=req.getParameter("name");
		String website=req.getParameter("website");
		long phone=Long.parseLong(req.getParameter("phone"));
		branch.setName(name);
		branch.setWebsite(website);
		branch.setPhone(phone);
		Branch branch1 = branchService.saveBranch(branch);
		if (branch1 != null) {
			RequestDispatcher dispatcher = req.getRequestDispatcher("hospitalhome.jsp");
			dispatcher.forward(req, resp);
		} else {
			RequestDispatcher dispatcher = req.getRequestDispatcher("createhospital.jsp");
			dispatcher.forward(req, resp);

		}
	}
}
