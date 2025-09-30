package com.pluralsight;

import java.util.Scanner;


//Please provide the following information:
//Full name: Grover Smith
//Billing Street: 123 Main Street
//Billing City: Middleton
//Billing State: TX
//Billing Zip: 75111
//Shipping Street: 456 Big Sky Blvd
//Shipping City: Outer Rim
//Shipping State: TX
//Shipping Zip:

public class AddressBuilder {
    public static void main(String[] args) {
        StringBuilder Address = new StringBuilder();

        Scanner input = new Scanner(System.in);

        System.out.println("Please enter the following information\nFull name:");
        String name = input.nextLine().trim();
        Address.append("Full Name: ").append(name).append("\n\n");

        System.out.println("Billing Street:");
        String bAddress = input.nextLine().trim();
        Address.append("Billing Street: ").append(bAddress).append("\n");

        System.out.println("Billing City:");
        String bCity = input.nextLine().trim();
        Address.append("Billing City: ").append(bCity).append("\n");

        System.out.println("Billing State:");
        String bState = input.nextLine().trim();
        Address.append("Billing State: ").append(bState).append("\n");

        System.out.println("Billing Zip:");
        String bZip = input.nextLine().trim();
        Address.append("Billing Zip: ").append(bZip).append("\n\n");

        System.out.println("Shipping Street:");
        String sAddress = input.nextLine().trim();
        Address.append("Shipping Street: ").append(sAddress).append("\n");

        System.out.println("Shipping City");
        String sCity = input.nextLine().trim();
        Address.append("Shipping City: ").append(sCity).append("\n");

        System.out.println("Shipping State");
        String sState = input.nextLine().trim();
        Address.append("Shipping State: ").append(sState).append("\n");

        System.out.println("Shipping Zip:");
        String sZip = input.nextLine().trim();
        Address.append("Shipping Zip: ").append(sZip).append("\n");

        System.out.println(Address.toString());

    }
}
