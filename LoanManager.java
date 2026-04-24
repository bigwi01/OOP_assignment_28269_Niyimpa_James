package com.bankkigali.loan;

public class LoanManager extends Loan implements Payable {

    private String officerName;
    private String branchLocation;
    private double remainingBalance;

    public LoanManager(String id, String type, double amount,double rate, int duration, String status,String officer, String branch) {
        super(id, type, amount, rate, duration, status);
        this.officerName = officer;
        this.branchLocation = branch;
        this.remainingBalance = amount;
    }

    @Override
    public double calculateInterest() {
        return getLoanAmount() * getInterestRate() / 100;
    }

    @Override
    public double calculateMonthlyInstallment() {
        return calculateTotalRepayment() / getLoanDuration();
    }

    @Override
    public boolean checkEligibility() {
        return getLoanAmount() > 0 && getInterestRate() > 0;
    }

    @Override
    public void approveLoan() {
        setLoanStatus("APPROVED");
    }

    @Override
    public void rejectLoan() {
        setLoanStatus("REJECTED");
    }

    @Override
    public double calculateTotalRepayment() {
        return getLoanAmount() + calculateInterest();
    }

    @Override
    public String generateLoanReport() {
        return "=== LOAN REPORT ===" + toString();
    }

    @Override
    public boolean validateLoanDetails() {
        return getLoanAmount() > 0 && getInterestRate() > 0 && getLoanDuration() > 0;
    }

    @Override
    public void processPayment(double amount) {
        remainingBalance -= amount;
    }

    @Override
    public double calculateRemainingBalance() {
        return remainingBalance;
    }

    @Override
    public String generatePaymentReceipt() {
        return "Remaining Balance: " + remainingBalance;
    }
}