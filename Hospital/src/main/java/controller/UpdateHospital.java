package controller;

import java.io.IOException;

import javax.persistence.EntityManager;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.HospitalDao;
import dto.Hospital;
@WebServlet("/update")
public class UpdateHospital extends HttpServlet {
	Hospital hospital = new Hospital();
	HospitalDao dao = new HospitalDao();

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id = Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		String website = req.getParameter("website");
		long phone = Long.parseLong(req.getParameter("phone"));

		hospital.setId(id);
		hospital.setName(name);
		hospital.setWebsite(website);
		hospital.setPhone(phone);

		Hospital hospital2 = dao.updateHospital(hospital);
		if (hospital2 != null) {
			RequestDispatcher dispatcher = req.getRequestDispatcher("hospitalhome.jsp");
			dispatcher.forward(req, resp);

		} else {
			RequestDispatcher dispatcher = req.getRequestDispatcher("updatehospital.jsp");
			dispatcher.forward(req, resp);
		}
	}
}
