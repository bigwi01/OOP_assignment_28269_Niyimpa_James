package com.bankkigali.loan;

public class StudentLoan extends LoanManager {

    private String university;

    public StudentLoan(String id, double amount, double rate, int duration, String university) {
        super(id,"Student",amount,rate,duration,"PENDING","Officer E","Kigali");
        this.university = university;
    }

    @Override
    public boolean checkEligibility() {
        return university != null;
    }

    @Override
    public double calculateInterest() {
        return getLoanAmount() * 0.05;
    }

    @Override
    public String generateLoanReport() {
        return super.generateLoanReport() + "\nUniversity: " + university;
    }
}