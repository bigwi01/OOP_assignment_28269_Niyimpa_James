package com.bankkigali.loan;

public class PersonalLoan extends LoanManager {

    private String employmentStatus;

    public PersonalLoan(String id, double amount, double rate, int duration, String employmentStatus) {
        super(id,"Personal",amount,rate,duration,"PENDING","Officer A","Kigali");
        this.employmentStatus = employmentStatus;
    }

    @Override
    public boolean checkEligibility() {
        return employmentStatus.equalsIgnoreCase("employed");
    }

    @Override
    public String generateLoanReport() {
        return super.generateLoanReport() + "\nEmployment: " + employmentStatus;
    }

    @Override
    public double calculateInterest() {
        return getLoanAmount() * 0.12;
    }
}