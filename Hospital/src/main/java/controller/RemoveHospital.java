package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.HospitalDao;
import dto.Hospital;
import service.HospitalService;
@WebServlet("/delete")
public class RemoveHospital extends HttpServlet {
HospitalDao dao=new HospitalDao();
Hospital hospital=new Hospital();
@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int id=Integer.parseInt(req.getParameter("id"));
		hospital.setId(id);
		Hospital hospital2=dao.removeHospital(id);
		if (hospital2!=null) {
			RequestDispatcher dispatcher=req.getRequestDispatcher("hospitalhome.jsp");
			dispatcher.forward(req, resp);
			
		}
		else {
			RequestDispatcher dispatcher=req.getRequestDispatcher("updatehospital.jsp");
			dispatcher.forward(req, resp);
		}
	}

}
