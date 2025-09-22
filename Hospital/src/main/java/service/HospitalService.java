package service;

import java.util.List;

import dao.HospitalDao;
import dto.Hospital;

public class HospitalService {
	HospitalDao hospitalDao=new HospitalDao();
 public Hospital saveHospital( Hospital hospital) {
	return hospitalDao.saveHospital(hospital);
}
 public Hospital updateHospital(Hospital hospital) {
	return hospitalDao.updateHospital(hospital);
}
 public Hospital removeHospital(int id) {
	 return hospitalDao.removeHospital(id);
	
}
 public Hospital getHospitalServiceById(int id) {
	return hospitalDao.editHospital(id);
}
 public List<Hospital> getAllHospital() {
	return hospitalDao.getAllHospital();
}
}
