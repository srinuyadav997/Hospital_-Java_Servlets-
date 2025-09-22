package controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dto.Address;
import service.AddressService;

@WebServlet("/")
public class CreateAddress extends HttpServlet {
	Address address = new Address();
	AddressService addressService = new AddressService();

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String name = req.getParameter("name");
		String city = req.getParameter("city");
		int pincode = Integer.parseInt(req.getParameter("pincode"));
		String state = req.getParameter("state");
		address.setName(name);
		address.setCity(city);
		address.setState(state);
		address.setPincode(pincode);

		Address address1 = addressService.saveAddress(address);
		if (address1 != null) {
			RequestDispatcher dispatcher = req.getRequestDispatcher("hospitalhome.jsp");
			dispatcher.forward(req, resp);
		} else {
			RequestDispatcher dispatcher = req.getRequestDispatcher("createhospital.jsp");
			dispatcher.forward(req, resp);

		}
	}

	
}
