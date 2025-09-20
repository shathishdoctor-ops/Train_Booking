package IRCTC;

import java.util.Scanner;
public class ConfirmBooking_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("---------------Welcome-----------------");
        System.out.print("Enter number of passengers (max 3): ");
        int n = sc.nextInt();
        sc.nextLine();

        // Declare fixed objects
         TicketBooking obj1 = null, obj2 = null, obj3 = null;
        TrainBooking train1 = null, train2 = null, train3 = null;

        for (int i = 1; i <= n; i++) {
            System.out.println("\n--- Enter details for Passenger " + i + " ---");

            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            System.out.print("Enter your Source: ");
            String source = sc.nextLine();

            System.out.print("Enter your destination: ");
            String destination = sc.nextLine();

            System.out.print("Enter the date (dd-mm-yyyy): ");
            String date = sc.nextLine();

            System.out.print("Enter your age: ");
            int age = sc.nextInt();

          /*  System.out.print("Enter No of Bookings: ");
            int noOfBooking = sc.nextInt();
            sc.nextLine();*/
            sc.nextLine();
            System.out.println("Enter type of Berth : \n Lower Berth \n Middle Berth \n Upper Berth");
            String berth = sc.nextLine();

            System.out.println("Enter your preferred Class: \n1. Sleeper Class : Rs.800 \n2. AC Class: Rs.600 \n3. Economic : Rs.180");
            int classsec = sc.nextInt();
            sc.nextLine();

            String className;
            int price;
            switch (classsec) {
                case 1: className = "Sleeper"; price = 800; break;
                case 2: className = "AC"; price = 600; break;
                case 3: className = "Economic"; price = 180; break;
                default: className = "Unknown"; price = 0;
            }

            // assign to correct object
            if (i == 1) {
                obj1 = new TicketBooking(name, source, destination, age);
                train1 = new TrainBooking(berth, className, price, date);
            } else if (i == 2) {
                obj2 = new TicketBooking(name, source, destination, age);
                train2 = new TrainBooking(berth, className, price, date);
            } else if (i == 3) {
                obj3 = new TicketBooking(name, source, destination, age);
                train3 = new TrainBooking(berth, className, price, date);
            }
        }

        // Print summary
        System.out.println("\n========= Booking Summary =========");
        if (obj1 != null) { obj1.value(); train1.valuetrain(); System.out.println("-----------------------------------"); }
        if (obj2 != null) { obj2.value(); train2.valuetrain(); System.out.println("-----------------------------------"); }
        if (obj3 != null) { obj3.value(); train3.valuetrain(); System.out.println("-----------------------------------"); }
        System.out.println(obj1.getName());
        System.out.println(obj2.getName());
    }
}