package com.hdfc.bank.models;

public class PersonalLoan extends Loans{
    private String purpose;
    public PersonalLoan(int loanId, String customerName, double loanAmount,String purpose) {
        super(loanId, customerName, loanAmount);
        this.purpose=purpose;
    }

    @Override
    public double calculateEmi() {
        System.out.println("Enter the Type of Personal Loan");

        double rate = 0.12 / 12; // 12% annual interest rate, monthly
        int tenure = 60; // 5 years = 60 months

        double emi = (getLoanAmount() * rate * Math.pow(1 + rate, tenure)) /
                (Math.pow(1 + rate, tenure) - 1);

        return emi;
    }


    @Override
    public void printInfo( ){
        super.printInfo();
        System.out.println("Loan Purpose- "+purpose);
    }


}
