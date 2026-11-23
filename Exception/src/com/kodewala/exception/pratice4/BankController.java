package com.kodewala.exception.pratice4;

public class BankController {

    public static void main(String[] args) {

        BankService2 service = new BankService2();

        try {

            service.getAccount();

        } catch (RuntimeException e) {

            System.out.println("Controller: " + e.getMessage());

        } finally {

            System.out.println("Bank transaction completed");
        }
    }
}
