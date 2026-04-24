package com.bankkigali.loan;

public class BusinessLoan extends LoanManager {

    private String businessName;

    public BusinessLoan(String id, double amount, double rate, int duration, String businessName) {
        super(id,"Business",amount,rate,duration,"PENDING","Officer D","Kigali");
        this.businessName = businessName;
    }

    @Override
    public boolean checkEligibility() {
        return businessName.length() > 2;
    }

    @Override
    public double calculateInterest() {
        return getLoanAmount() * 0.15;
    }

    @Override
    public String generateLoanReport() {
        return super.generateLoanReport() + "\nBusiness: " + businessName;
    }
}