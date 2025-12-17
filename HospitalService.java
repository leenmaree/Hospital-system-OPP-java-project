// Name : Leen Maree , ID: 1230166 , Lecture sec:6 , lab sec:11

package project;

public class HospitalService {
	private String serviceName;
	private double serviceCost;
	private PatientBase patient;

	HospitalService(String serviceName, double serviceCost, PatientBase patient) {
		super();
		this.serviceName = serviceName;
		this.serviceCost = serviceCost;
		this.patient = patient;
	} /*
		  to fill,default constructor because we will be using it in the same package,
		  and it is safer
		 */

	// Generating setters and getters

	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public double getServiceCost() {
		return serviceCost;
	}

	public void setServiceCost(double serviceCost) {
		this.serviceCost = serviceCost;
	}

	public PatientBase getPatient() {
		return patient;
	}

	public void setPatient(PatientBase patient) {
		this.patient = patient;
	}

	@Override // overriding a method from the father (object) class
	public String toString() {
		return "[" + "Service Name:" + this.serviceName + " ," + "Service cost: " + this.serviceCost + " ,"
				+ "Patient that used this service: " + this.patient + "]";
	}

}
