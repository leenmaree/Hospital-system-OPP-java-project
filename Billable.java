// Name : Leen Maree , ID: 1230166 , Lecture sec:6 , lab sec:11
package project;

public interface Billable {
	/*
	 this interface carry 2 requirements that are the tax rate , and the abstract
	  method calculateBill that will be implemented in other classes
	 */
	double TAX_RATE = 10; /*
							  assumed ,and it can be written as public static final but java already does
							  it because it is an interface
							 */

	double calculateBill(); // abstract method from an abstract class

}
