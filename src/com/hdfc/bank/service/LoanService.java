package com.hdfc.bank.service;
import com.hdfc.bank.models.HomeLoan;
import com.hdfc.bank.models.Loans;
import com.hdfc.bank.models.PersonalLoan;

public class LoanService {
    private Loans loans;

    // Constructor
    public LoanService(Loans loans) {
        this.loans = loans;
    }

    public void printEMIDetails() {
        System.out.println("--------------------------------");
        System.out.println(Loans.Bank_Name);

        if(loans instanceof HomeLoan){
            HomeLoan h = (HomeLoan) loans;
            h.printInfo();
        } else if (loans instanceof PersonalLoan) {
            PersonalLoan p = (PersonalLoan) loans;
            p.printInfo();
        }

        System.out.println("Monthly EMI- " + loans.calculateEmi());
    }
}
