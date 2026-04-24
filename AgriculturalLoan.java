package com.bankkigali.loan;

public class AgriculturalLoan extends LoanManager {

    private double farmSize;

    public AgriculturalLoan(String id, double amount, double rate, int duration, double farmSize) {
        super(id,"Agricultural",amount,rate,duration,"PENDING","Officer F","Kigali");
        this.farmSize = farmSize;
    }

    @Override
    public boolean checkEligibility() {
        return farmSize > 1;
    }

    @Override
    public double calculateInterest() {
        return getLoanAmount() * 0.07;
    }

    @Override
    public String generateLoanReport() {
        return super.generateLoanReport() + "\nFarm Size: " + farmSize;
    }
}