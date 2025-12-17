// Name : Leen Maree , ID: 1230166 , Lecture sec:6 , lab sec:11
package project;
import java.util.*; 
public abstract class PatientBase implements Billable,Comparable<PatientBase>{ // the father class that implements two interfaces, one is created (Billable) and another already exits in java lang (Comparable)
	private String patientId;
	private String name ;
	private int age ;
	private String medicalHistorty ;
	private Department department ;
	private ArrayList<HospitalService> services = new ArrayList<>() ; // initialized to avoid NullPointerException
	 PatientBase(String patientId, String name, int age, String medicalHistorty, Department department) {
		super();
		this.patientId = patientId;
		this.name = name;
		this.age = age;
		this.medicalHistorty = medicalHistorty;
		this.department = department;
	} // we will use this in the driver to fill , default constructor because we will be using it in the same package, and it is safer 
	// Generating setters and getters for each attribute 
	public String getPatientId() {
		return patientId;
	}
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getMedicalHistorty() {
		return medicalHistorty;
	}
	public void setMedicalHistorty(String medicalHistort) {
		this.medicalHistorty = medicalHistort;
	}
	public Department getDepartment() {
		return department;
	}
	public void setDepartment(Department department) {
		this.department = department;
	}
	public ArrayList<HospitalService> getServices() {
		return services;
	}
	public void setServices(ArrayList<HospitalService> services) {
		this.services = services;
	}
	public void addService (HospitalService s)// to add a service to the ArrayList of services
	{
	this.services.add(s);
	} 
	public abstract double calculateBill(); // abstract method that will be implemented in the sons of this class
	
	@Override // this override comes from the father of this class which is the object class
	 // overriding a method from the father (object) class 
public String toString() 
{
	return"[Patient's ID : "+patientId +" ,"+"Patient's name :"+name+" ,"+"Patient's age :"+age+" ,"+"Patient's medical history: "+this.medicalHistorty+" ," + "Patient's Bill ammount :" +calculateBill()+" ,"+this.department.toString()+ "]";
	}
public double getTotalServiceCost() // this method calculates the total service cost for each patient that will be used to calculate the bill
{
	double total =0;
for(HospitalService s :services)
{
	total+=s.getServiceCost();
	}
return total ;
}
// overloading a method

public String toString(String name , int age)

{
	return "["+"Patient's name; "+this.name+" ,"+ "Patient's age: "+this.age+" ," +"Patient's Bill: "+this.calculateBill()+"]";
	
}
}
