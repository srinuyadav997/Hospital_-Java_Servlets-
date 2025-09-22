package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


import dto.Hospital;
import service.HospitalService;

@WebServlet("/create")
public class CreateHospital extends HttpServlet {
	Hospital hospital = new Hospital();
	HospitalService hospitalService=new HospitalService();

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String website = req.getParameter("website");
		long phone = Long.parseLong(req.getParameter("phone"));
		
		hospital.setName(name);
		hospital.setWebsite(website);
		hospital.setPhone(phone);
		
		Hospital hospital1=hospitalService.saveHospital(hospital);
		if (hospital1!=null) {
			RequestDispatcher dispatcher=req.getRequestDispatcher("hospitalhome.jsp");
			dispatcher.forward(req, resp);
		}
		else {
			RequestDispatcher dispatcher=req.getRequestDispatcher("createhospital.jsp");
			dispatcher.forward(req, resp);
			
		}

	}
}
