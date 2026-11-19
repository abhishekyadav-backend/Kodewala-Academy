 package com.kodewala.pratice4;

public class GooglePay implements IPayment,IRefund,ITransaction{

    @Override
    public void processPayment(double amount) {

        if (validatePayment(amount)) {
            System.out.println("GooglePay Payment Processing: " + amount);

            generateTransactionId();

            System.out.println("Payment Successful");
        }
    }

    @Override
    public boolean validatePayment(double amount) {
        if (amount >= 100) {
            System.out.println("Payment Validation Successful");
            return true;
        }

        System.out.println("Minimum payment should be 100");
        return false;
    }

    @Override
    public void processRefund(double amount) {
        System.out.println("Refund Processing: " + amount);
        refundStatus();
    }

    @Override
    public void getTransactionDetails() {
        System.out.println("GooglePay Transaction Details");
    }
}

