// Name : Leen Maree , ID: 1230166 , Lecture sec:6 , lab sec:11

package project;

import java.util.*;

public class Driver {

	public static void main(String[] args) {
		// creation an ArrayList of patients
		ArrayList<PatientBase> patients = new ArrayList<>();// initialized to avoid NullPointerException
		// creation an ArrayList of hospital services
		ArrayList<HospitalService> services = new ArrayList<>();// initialized to avoid NullPointerException
		// creation objects of department and filling them with the info using a constructor
		Department d1 = new Department("1", "Star");
		Department d2 = new Department("2", "Moon");
		Department d3 = new Department("3", "Bloom");
// creation of objects of patients of different types(long term, emergency ) and then adding them to the patients ArrayList
		LongTermPatient p1 = new LongTermPatient("123", "Sam", 14, "Diabetes", d1, 12, 100);
		patients.add(p1);
		EmergencyPatient p2 = new EmergencyPatient("111", "Amy", 35, "Calcaneal fracture", d2, 300);
		patients.add(p2);
		EmergencyPatient p3 = new EmergencyPatient("222", "Jack", 35, "Stomache ache", d2, 800);
		patients.add(p3);
		// creation objects of hospital services and then adding them the services ArrayList
		HospitalService h1 = new HospitalService("lab sets", 1000, p3);
		HospitalService h2 = new HospitalService("X-ray", 800, p3);
		services.add(h1);
		services.add(h2);
		// adding the services to the patients
		p3.addService(h2);
		p3.addService(h1);
		p1.addService(h2);
		p2.addService(h2);
		p1.addService(h1);
		// adding the patients to the departments
		d1.addPatient(p1);
		d2.addPatient(p3);
		d2.addPatient(p2);

		// creation an ArrayList of doctors
		ArrayList<Doctor> doctors = new ArrayList<>();// initialized to avoid NullPointerException
		Doctor dr1 = new Doctor("989", "Ahmad", "Surgeon", "PhD", 40000, 16, 2500, d3);
// creation objects of doctors and then adding them to the doctors ArrayList
		doctors.add(dr1);
		Doctor dr2 = new Doctor("987", "Suzan", "Surgeon", "Master", 8000, 17, 1500, d1);
		doctors.add(dr2);
		// adding the doctors to the departments
		d3.addDoctor(dr1);
		d1.addDoctor(dr2);
		// calling the method generateBill on p3 for example
		generateBill(p3);
		// calling the method sortDoctorsBySalary
		sortDoctorsBySalary(doctors);
		// printing the doctors within a sorted salary
		for (int i = 0; i < doctors.size(); i++) {
			System.out.println(doctors.get(i));
			System.out.println();

		}

		/*
		 calling the sort method that is implemented in the classes LongTermPateint
		  and EmergencyPatient, and these two classes implemented the comparTo method
		  according the bill which these two classes implement Comparable because the
		 father (PatientBase) implements it
		 */
		Collections.sort(patients); /*we put Collections first because sort is a static method, so we have to put
									 the class in front*/
		// printing the patients within a sorted bill
		for (int i = 0; i < patients.size(); i++) {
			System.out.println(patients.get(i));
			System.out.println();
		}
		// calling the method calculateTotalpatientBill
		calculateTotalpatientBill(patients);
		// printing the total bill amount for every patient in the system
		System.out
				.println("The toatl amount of bills of all patients is :" + calculateTotalpatientBill(patients) + "\n");

	}

	public static void sortDoctorsBySalary(ArrayList<Doctor> doctors)

	{/* this is a method which sort the doctors according to their salary */
		Collections.sort(doctors);/* we put Collections first because sort is a static method, so we have to put
									 the class in front*/

	}

	public static double calculateTotalpatientBill(ArrayList<PatientBase> patients) {
		/*
		  this is a method includes a loop that loops on patients ArrayList and adds to
		  sum the bill for each patient
		 */
		double sum = 0;
		for (PatientBase p : patients) {
			sum += p.calculateBill(); // calling calculateBill for each patient
		}
		return sum;
	}

	public static void generateBill(PatientBase p) {
		/* this is a method prints some information about a patient */
		System.out.println(p.toString(p.getName(), p.getAge()));
		System.out.println();
	}

}
