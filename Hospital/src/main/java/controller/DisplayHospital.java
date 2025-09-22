package controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dto.Hospital;
import service.HospitalService;

@WebServlet("/getalldetails")
public class DisplayHospital extends HttpServlet {
	HospitalService hospitalService = new HospitalService();

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		List<Hospital> list = hospitalService.getAllHospital();
		if (list.size() > 0) {
			req.setAttribute("hospitals", list);
			RequestDispatcher dispatcher = req.getRequestDispatcher("getalldetails.jsp");
			dispatcher.forward(req, resp);
		} else {
			RequestDispatcher dispatcher = req.getRequestDispatcher("hospitalhome.jsp");
			dispatcher.forward(req, resp);
		}
	}

}
