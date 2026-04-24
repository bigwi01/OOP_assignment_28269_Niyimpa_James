package com.bankkigali.loan;

public class Repayment {

    private String paymentId;
    private double amountPaid;
    private Loan loan;
    private double remaining;

    public Repayment(String paymentId, Loan loan, double amountPaid) {
        this.paymentId = paymentId;
        this.loan = loan;
        this.amountPaid = amountPaid;
    }

    public void updateRemaining(double r) {
        this.remaining = r;
    }

    @Override
    public String toString() {
        return "PaymentID=" + paymentId +", Paid=" + amountPaid +", Remaining=" + remaining;
    }
}