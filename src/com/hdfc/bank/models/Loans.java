package com.hdfc.bank.models;

public abstract class Loans {
    private int loanId;
    private String CustomerName;
    private double loanAmount;
    public static final String Bank_Name="HDFC_LIFE";
    public int getLoanId() {
        return loanId;
    }

    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }

    public String getCustomerName() {
        return CustomerName;
    }

    public void setCustomerName(String customerName) {
        CustomerName = customerName;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public Loans(int loanId, String customerName, double loanAmount) {
        this.loanId = loanId;
        CustomerName = customerName;
        this.loanAmount = loanAmount;
    }

    public abstract double calculateEmi();

    public void printInfo(){
        System.out.println("Loan Id: "+loanId+" | "+"Customer Name: "+CustomerName+" | "+"Loan Amount: "+loanAmount);
    }

    @Override
    public String toString() {
        return "Loans{" +
                "loanId=" + loanId +
                ", CustomerName='" + CustomerName + '\'' +
                ", loanAmount=" + loanAmount +
                '}';
    }
}
