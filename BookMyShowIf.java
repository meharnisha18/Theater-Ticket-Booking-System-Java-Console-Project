package com.mycompany.bookmyshowif;

import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BookMyShowIf {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter Username: ");
        String username = sc.nextLine();

      
        System.out.println("\n1. Leo");
        System.out.println("2. Jailer");
        System.out.println("3. Avengers");

        System.out.print("Select Movie (name or number): ");
        String input = sc.next().toLowerCase();

        String movie = "";
        int price = 0;
        String showTime = "";

      
        if (input.equals("1") || input.equals("leo")) {
            movie = "Leo";
            price = 150;
            showTime = "10:00 AM";
        }
        else if (input.equals("2") || input.equals("jailer")) {
            movie = "Jailer";
            price = 120;
            showTime = "1:00 PM";
        }
        else if (input.equals("3") || input.equals("avengers")) {
            movie = "Avengers";
            price = 200;
            showTime = "6:00 PM";
        }
        else {
            System.out.println("❌ Invalid Movie");
            return;
        }

        // 🎟 TICKETS
        System.out.print("Enter Tickets: ");
        int tickets = sc.nextInt();

        int total = tickets * price;

        // 🕒 CURRENT TIME
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter format =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        // 🧾 BILL
        System.out.println("\n===== BILL =====");
        System.out.println("User: " + username);
        System.out.println("Movie: " + movie);
        System.out.println("Show Time: " + showTime);
        System.out.println("Tickets: " + tickets);
        System.out.println("Total: ₹" + total);
        System.out.println("Time: " + now.format(format));
        System.out.println("=================");
    }
}