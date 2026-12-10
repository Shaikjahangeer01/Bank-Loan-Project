package com.bank.project;

public interface Loan {

	public abstract double getCustomerSalary();

	public abstract int getCustomerAge();

	int getCibiScore();

	double getROI();

	boolean validateAadhar();

	boolean validatePan();

	boolean validatePhone();

}
