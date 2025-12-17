// Name : Leen Maree , ID: 1230166 , Lecture sec:6 , lab sec:11

package project;

public class LongTermPatient extends PatientBase {
	private int daysAdmitted;
	private double dailyRate;

	LongTermPatient(String id, String name, int age, String histo, Department dep, int daysAdmitted, double dailyRate) {
		super(id, name, age, histo, dep);
		this.daysAdmitted = daysAdmitted;
		this.dailyRate = dailyRate;
	} /*
		  to fill ,default constructor because we will be using it in the same package,
		  and it is safer
		 */
//Generating setters and getters

	public int getDaysAdmitted() {
		return daysAdmitted;
	}

	public void setDaysAdmitted(int daysAdmitted) {
		this.daysAdmitted = daysAdmitted;
	}

	public double getDailyRate() {
		return dailyRate;
	}

	public void setDailyRate(double dailyRate) {
		this.dailyRate = dailyRate;
	}

	@Override // implementing a method
	public double calculateBill() { // Implementing the abstract method here

		return (daysAdmitted * dailyRate) + (getTotalServiceCost() * (1 + TAX_RATE));
	}

	@Override /* implementing a method and comparing longTermPatients according their bill
				 that the Collections.sort will be using this method to sort them*/
	public int compareTo(PatientBase o) {
		// TODO Auto-generated method stub
		if (this.calculateBill() > o.calculateBill())
			return 1;
		else if (this.calculateBill() < o.calculateBill())
			return -1;
		else
			return 0;
	}

}
