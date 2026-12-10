package com.bank.project;

public class EducationalLoan extends LoanImpl {

    void educationalLoanDocInfo() {
        System.out.println("Educational Loan Documents submitted successfully !!");
    }

    double getCourseFee() {
        System.out.println("Enter your course fee : ");
        double fee = sc.nextDouble();
        return fee;
    }

    double getAcademicPercentage() {
        System.out.println("Enter your academic percentage : ");
        double percentage = sc.nextDouble();
        return percentage;
    }

    boolean validateAdmission() {
        System.out.println("Do you have admission confirmation? (yes/no)");
        String admission = sc.next();

        return admission.equalsIgnoreCase("yes");
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Shaik Bank !!");
        System.out.println("Enquiry for Educational Loan");

        EducationalLoan el = new EducationalLoan();

        int age = el.getCustomerAge();
        double percentage = el.getAcademicPercentage();
        double fee = el.getCourseFee();

        int cibil = el.getCibiScore();

        if (age >= 17 && age <= 35
                && percentage >= 50
                && fee > 0
                && cibil >= 300 && cibil <= 900
                && el.validateAdmission()
                && el.validateAadhar()
                && el.validatePan()
                && el.validatePhone()) {

            System.out.println("Congratulations !! You are eligible for Educational Loan");

            System.out.println("Your Loan Rate Of Interest is : " + el.getROI());

            el.educationalLoanDocInfo();

        } else {

            System.out.println("Sorry !! You are rejected for Educational Loan");

        }
    }
}