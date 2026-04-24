package com.bankkigali.loan;

public class CarLoan extends LoanManager {

    private String carModel;

    public CarLoan(String id, double amount, double rate, int duration, String carModel) {
        super(id,"Car",amount,rate,duration,"PENDING","Officer C","Kigali");
        this.carModel = carModel;
    }

    @Override
    public boolean checkEligibility() {
        return carModel != null;
    }

    @Override
    public double calculateInterest() {
        return getLoanAmount() * 0.10;
    }

    @Override
    public String generateLoanReport() {
        return super.generateLoanReport() + "\nCar Model: " + carModel;
    }
}