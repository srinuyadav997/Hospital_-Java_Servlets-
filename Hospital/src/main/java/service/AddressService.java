package service;

import java.util.List;

import dao.AddressDao;
import dto.Address;

public class AddressService {
	AddressDao addressDao = new AddressDao();

	public Address saveAddress(Address address) {
		return addressDao.saveAddress(address);
	}

	public Address updateAddress(Address address) {
		return addressDao.updateAddress(address);
	}

	public Address removeAddress(int id) {
		return addressDao.removeAddress(id);

	}

	public Address getAddressById(int id) {
		return addressDao.editAddress(id);
	}

	public List<Address> getAllAddress() {
		return addressDao.getAllAddress();
	}
}
