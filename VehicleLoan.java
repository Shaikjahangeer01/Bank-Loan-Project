package com.bank.project;

public class VehicleLoan extends LoanImpl {

	void getVehicleLoandocInfo() {
		System.out.println("Vehicle Loan Document info submitted successfully !!");
	}

	public static void main(String[] args) {
		System.out.println("Welcome to Shaik bank !!");
		System.out.println("Enquiry for Vehicle Loan");
		
		VehicleLoan vl = new VehicleLoan();

		double salary = vl.getCustomerSalary();
		int age = vl.getCustomerAge();
		int cibil = vl.getCibiScore();

		if (salary >= 700000.00 && age >= 22 && (cibil >= 300 && cibil <= 900) && vl.validateAadhar()
				&& vl.validatePan() && vl.validatePhone()) {
			System.out.println("Congrtualtions !! You are eligible for Vehicle Loan ");
			System.out.println("Your Loan Rate Of interest uis : " + vl.getROI());
			vl.getVehicleLoandocInfo();
		} else {
			System.out.println("Sorry !! You are rejected for Vehicle Loan ");
		}

	}

}