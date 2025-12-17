// Name : Leen Maree , ID: 1230166 , Lecture sec:6 , lab sec:11
package project;

import java.util.*;

public class Department {
	private String departmentId;
	private String name;
	private ArrayList<PatientBase> patients = new ArrayList<>();// initialized to avoid NullPointerException
	private ArrayList<Doctor> doctors = new ArrayList<>();// initialized to avoid NullPointerException

	Department(String departmentId, String name) {
		this.departmentId = departmentId;
		this.name = name;
	}   /* 
        to fill ,default constructor because we will be using it in the same package,
		  and it is safer
		 */

	// Generating setters and getters
	public String getDepartmentId() {
		return departmentId;
	}

	public void setDepartmentId(String departmentId) {
		this.departmentId = departmentId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<PatientBase> getPatients() {
		return patients;
	}

	public void setPatients(ArrayList<PatientBase> patients) {
		this.patients = patients;
	}

	public ArrayList<Doctor> getDoctors() {
		return doctors;
	}

	public void setDoctors(ArrayList<Doctor> doctors) {
		this.doctors = doctors;
	}

	public void addDoctor(Doctor d) { // to add doctors to this department

		doctors.add(d);
	}

	public void addPatient(PatientBase p) { // to add patient to this department

		patients.add(p);

	}

	@Override // overriding a method from the father (object) class
	public String toString() {
		return "Department's ID :" + departmentId + " ," + " Department's Name :" + name;
	}

}
