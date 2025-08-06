package com.hdfc.bank.main;

import com.hdfc.bank.models.HomeLoan;
import com.hdfc.bank.models.Loans;
import com.hdfc.bank.models.PersonalLoan;
import com.hdfc.bank.service.LoanService;

public class Main {
    public static void main(String[] args) {


        Loans h = new HomeLoan(101, "John", 500000,"Mumbai");
        Loans p=new PersonalLoan(102,"Messi",4000000,"Education");
        LoanService service = new LoanService(h);
        LoanService service1=new LoanService(p);
        service.printEMIDetails();
        service1.printEMIDetails();
    }
}