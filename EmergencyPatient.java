// Name : Leen Maree , ID: 1230166 , Lecture sec:6 , lab sec:11

package project;

public class EmergencyPatient extends PatientBase {
	private double emergencyFee;

	EmergencyPatient(String id, String name, int age, String histo, Department dep, double emergencyFee) {
		super(id, name, age, histo, dep);
		this.emergencyFee = emergencyFee;

	} /*
		  to fill,default constructor because we will be using it in the same package,
		  and it is safer
		 */
	// Generating setters and getters

	public double getEmergencyFee() {
		return emergencyFee;
	}

	public void setEmergencyFee(double emergencyFee) {
		this.emergencyFee = emergencyFee;
	}

	@Override // Implementing a method

	public double calculateBill() {

		return this.emergencyFee + getTotalServiceCost() * (1 + TAX_RATE);
	}

	@Override /* Implementing a method and comparing emergency patients according their bill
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
