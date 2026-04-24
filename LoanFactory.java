package com.bankkigali.loan;

public class LoanFactory {

    public static Loan create(String type, String id, double amount, double rate, int duration, Object extra) {

        switch(type.toLowerCase()) {

            case "personal":
                return new PersonalLoan(id, amount, rate, duration, (String)extra);

            case "home":
                return new HomeLoan(id, amount, rate, duration, (double)extra);

            case "car":
                return new CarLoan(id, amount, rate, duration, (String)extra);

            case "business":
                return new BusinessLoan(id, amount, rate, duration, (String)extra);

            case "student":
                return new StudentLoan(id, amount, rate, duration, (String)extra);

            case "agricultural":
                return new AgriculturalLoan(id, amount, rate, duration, (double)extra);

            default:
                throw new IllegalArgumentException("Invalid type");
        }
    }
}