package com.pluralsight;

import java.util.Scanner;

public class TheaterReservationApp {
    public static void main(String[] args) {
        String numberOfTickets;
        Scanner scanner = new Scanner(System.in);

        String name = getInput(scanner, "What is your full name?");
        String date = getInput(scanner, "Enter date of show: (MM/DD/YYYY)");
        String tickets = getInput(scanner, "How many tickets?");
        int ticketsNum = Integer.parseInt(tickets);

        String[] names = name.split(" ");
        String firstName = names[0];
        String lastName = names[1];

        if (ticketsNum == 1) {
            numberOfTickets = "ticket";
        }
        else{
            numberOfTickets = "tickets";
        }


        System.out.printf("%s %s reserved for %s under (%s, %s)", ticketsNum, numberOfTickets, date, lastName, firstName);

    }

    public static String getInput(Scanner scanner, String prompt){
        System.out.println(prompt);
        return scanner.nextLine().trim();
    }
}