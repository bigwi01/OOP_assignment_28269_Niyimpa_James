package com.bankkigali.loan;

public class HomeLoan extends LoanManager {

    private double propertyValue;

    public HomeLoan(String id, double amount, double rate, int duration, double propertyValue) {
        super(id,"Home",amount,rate,duration,"PENDING","Officer B","Kigali");
        this.propertyValue = propertyValue;
    }

    @Override
    public boolean checkEligibility() {
        return propertyValue >= getLoanAmount();
    }

    @Override
    public double calculateInterest() {
        return getLoanAmount() * 0.08;
    }

    @Override
    public String generateLoanReport() {
        return super.generateLoanReport() + "\nProperty Value: " + propertyValue;
    }
}