
package com.bank.project;

public class GoldLoan extends LoanImpl {

    double getGoldWeight() {
        System.out.println("Enter gold weight in grams : ");
        double weight = sc.nextDouble();
        return weight;
    }

    int getGoldPurity() {
        System.out.println("Enter gold purity (18, 22 or 24) : ");
        int purity = sc.nextInt();
        return purity;
    }

    boolean validateGoldOwnership() {
        System.out.println("Is the gold owned by you? (yes/no)");
        String ownership = sc.next();

        return ownership.equalsIgnoreCase("yes");
    }

    double calculateGoldValue(double weight, int purity) {

        double pricePerGram = 0;

        if (purity == 18) {
            pricePerGram = 4500;
        } else if (purity == 22) {
            pricePerGram = 6000;
        } else if (purity == 24) {
            pricePerGram = 6500;
        }

        return weight * pricePerGram;
    }

    void goldLoanDocInfo() {
        System.out.println("Gold Loan Documents submitted successfully !!");
    }

    public static void main(String[] args) {

        System.out.println("Welcome to Shaik Bank !!");
        System.out.println("Enquiry for Gold Loan");

        GoldLoan gl = new GoldLoan();

        int age = gl.getCustomerAge();

        double weight = gl.getGoldWeight();

        int purity = gl.getGoldPurity();

        boolean ownership = gl.validateGoldOwnership();

        boolean aadhar = gl.validateAadhar();

        boolean pan = gl.validatePan();

        boolean phone = gl.validatePhone();

        if (age >= 18 && weight > 0
                && (purity == 18 || purity == 22 || purity == 24)
                && ownership && aadhar && pan && phone) {

            double goldValue = gl.calculateGoldValue(weight, purity);

            // Bank provides 75% of gold value as loan
            double loanAmount = goldValue * 0.75;

            System.out.println("Congratulations !! You are eligible for Gold Loan");

            System.out.println("Estimated Gold Value : " + goldValue);

            System.out.println("Eligible Loan Amount : " + loanAmount);

            gl.goldLoanDocInfo();

        } else {

            System.out.println("Sorry !! You are rejected for Gold Loan");

        }
    }
}
