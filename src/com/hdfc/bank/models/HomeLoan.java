package com.hdfc.bank.models;

public class HomeLoan extends Loans {

    private String propertyAddress;

    public HomeLoan(int loanId, String customerName, double loanAmount,String propertyAddress) {
        super(loanId, customerName, loanAmount);
        this.propertyAddress=propertyAddress;
    }

    @Override
    public double calculateEmi() {
        double rate = 0.08 / 12; // 8% annual interest rate, monthly
        int tenure = 240; // e.g., 20 years
        double emi = (getLoanAmount() * rate * Math.pow(1 + rate, tenure)) /
                (Math.pow(1 + rate, tenure) - 1);
        return emi;
    }
    @Override
    public void printInfo( ){
        super.printInfo();
        System.out.println("Home Address- "+propertyAddress);
    }

}
