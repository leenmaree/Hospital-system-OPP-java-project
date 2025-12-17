// Name : Leen Maree , ID: 1230166 , Lecture sec:6 , lab sec:11
package project;

public class Doctor implements Comparable<Doctor> { // implements an interface Comparable that is in java lang
	private String doctorId;
	private String name;
	private String specialty;
	private String degree;
	private double baseSalary;
	private double overTimeHours;
	private double overTimeRate;
	private Department department;


	Doctor(String doctorId, String name, String specialty, String degree, double baseSalary, double overTimeHours,
			double overTimeRate, Department department) {
		super();
		this.doctorId = doctorId;
		this.name = name;
		this.specialty = specialty;
		this.degree = degree;
		this.baseSalary = baseSalary;
		this.overTimeHours = overTimeHours;
		this.overTimeRate = overTimeRate;
		this.department = department;
	} /*
		 * to fill ,default constructor because we will be using it in the same package,
		 * and it is safer
		 */
	// Generating setters and getters

	public String getDoctorId() {
		return doctorId;
	}

	public void setDoctorId(String doctorId) {
		this.doctorId = doctorId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSpecialty() {
		return specialty;
	}

	public void setSpecialty(String specialty) {
		this.specialty = specialty;
	}

	public String getDegree() {
		return degree;
	}

	public void setDegree(String degree) {
		this.degree = degree;
	}

	public double getBaseSalary() {
		return baseSalary;
	}

	public void setBaseSalary(double baseSalary) {
		this.baseSalary = baseSalary;
	}

	public double getOverTimeHours() {
		return overTimeHours;
	}

	public void setOverTimeHours(double overTimeHours) {
		this.overTimeHours = overTimeHours;
	}

	public double getOverTimeRate() {
		return overTimeRate;
	}

	public void setOverTimeRate(double overTimeRate) {
		this.overTimeRate = overTimeRate;
	}

	public Department getDepartment() {
		return department;
	}

	public void setDepartment(Department department) {
		this.department = department;
	}

	public double calculateSalary() // this method calculates the salary using some provided info
	{
		double s = 0;
		// calculating salary according to degree, that is each degree has its own bonus
		if (this.degree.equals("Bachelor"))
			s += this.baseSalary + (0.1 * this.baseSalary);
		else if (this.degree.equals("Master"))
			s += this.baseSalary + (0.2 * this.baseSalary);
		else if (this.degree.equals("PhD"))
			s += this.baseSalary + (0.3 * this.baseSalary);
		else
			System.out.print("NO info");
		return s + this.calculateOverTimePay();/* the salary equals to extra hours work and the bonus according the
											 degree plus the base salary */

	}

	public double calculateOverTimePay() // if some doctors work extra hours
	{

		return this.overTimeHours * this.overTimeRate;
	}

	@Override // overriding a method from the father (object) class
	public String toString() {
		return "[Doctors's Name : " + this.name + " ," + "Doctors's Specialty: " + this.specialty + " ,"
				+ "Doctors's Degree: " + this.degree + " ," + "Doctors's Salary :" + calculateSalary() + " ,"
				+ this.department.toString() + "]";
	}

	@Override /* implementing a method and comparing doctors according their salary that the
			 Collection.sort will be using this method to sort*/
	public int compareTo(Doctor o) {
		if (this.calculateSalary() > o.calculateSalary())
			return 1;
		else if (this.calculateSalary() < o.calculateSalary())
			return -1;
		else
			return 0;
	}
}
