package com.bankkigali.loan;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== BANK OF KIGALI LOAN SYSTEM ===");

        String type = InputValidator.text(sc,"Type: ");
        String id = InputValidator.uniqueId(sc);
        double amount = InputValidator.positiveDouble(sc,"Amount: ");
        double rate = InputValidator.positiveDouble(sc,"Rate: ");
        int duration = InputValidator.positiveInt(sc,"Duration: ");

        Object extra = null;

        switch(type.toLowerCase()) {
            case "personal": extra = InputValidator.text(sc,"Employment: "); break;
            case "home": extra = InputValidator.positiveDouble(sc,"Property value: "); break;
            case "car": extra = InputValidator.text(sc,"Car model: "); break;
            case "business": extra = InputValidator.text(sc,"Business name: "); break;
            case "student": extra = InputValidator.text(sc,"University: "); break;
            case "agricultural": extra = InputValidator.positiveDouble(sc,"Farm size: "); break;
        }

        Loan loan = LoanFactory.create(type,id,amount,rate,duration,extra);

        if(loan.checkEligibility()) loan.approveLoan();
        else loan.rejectLoan();

        System.out.println(loan.generateLoanReport());

        System.out.println("Remaining operations done.");
    }
}