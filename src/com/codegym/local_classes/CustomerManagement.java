package com.codegym.local_classes;

import java.util.Scanner;

public class CustomerManagement {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Customer customer = new Customer(1, "Ty");
        System.out.println(customer);

        System.out.println("Please enter customer address: ");
        String address = scanner.nextLine();

        boolean isCorrectAddress = customer.validateAddress(address);
        if (isCorrectAddress) {
            System.out.println("Customer address is valid!");
        } else {
            System.out.println("Customer address is invalid!");
        }

        scanner.close();
    }
}
