package com.pluralsight;

import java.time.LocalDate;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;

public class TheaterReservations {
    static void main() {
        // name your scanner input
        Scanner userInput = new Scanner(System.in);

        // --- Declaring Variables ---
        String lastName;
        String firstName;
        String[] fullName;
        int ticketAmount;
        LocalDate reservationDate;

        // --- Get full name ---
//      Here we take the userInput, remove any spaces at the beginning or end,
//      and then split the string at the whitespace before passing each individual name into the array
        System.out.println("Please enter your name (First Name, Last Name): ");
        fullName = userInput.nextLine().strip().split("\\s+");

//      Now that the values are separated into an array like this,
//      we can go ahead and pass the first as the first name, and last as the last name
//      This prevents having to worry about any finicky users who either have really long names or just think they're funny
        firstName = fullName[0];
        lastName = fullName[fullName.length - 1];

        // --- Get show date ---
//      Go ahead and initialize this variable because it will be used as our formatter
//      That looks good! Now what we're going to do is go ahead and collect the date from the user
        System.out.println("Enter Reservation Date (MM/dd/yyyy): ");
        String userDate = userInput.nextLine();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        reservationDate = LocalDate.parse(userDate, formatter);

        System.out.print("How many tickets would you like? (#): ");
        ticketAmount =Integer.parseInt(userInput.nextLine());

        System.out.printf("%d tickets reserved for %s under %s, %s", ticketAmount, reservationDate.format(formatter), firstName, lastName);

    }
}
