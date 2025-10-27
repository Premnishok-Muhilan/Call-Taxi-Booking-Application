import core.TaxiManager;
import model.Customer;
import model.Booking;
import model.Taxi;
import service.BookingService;
import service.DisplayService;
import utils.LinearDistanceCalculator;
import utils.StandardFareCalculator;
import utils.LinearTravelTimeCalculator;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Initialize core components (Dependency Injection)
        BookingService bookingService = new BookingService(
                new LinearDistanceCalculator(),
                new StandardFareCalculator(),
                new LinearTravelTimeCalculator()
        );

        DisplayService displayService = new DisplayService();
        TaxiManager taxiManager = TaxiManager.getInstance();

        // Initialize taxis
        int totalTaxis = 4;
        taxiManager.addTaxis(totalTaxis);


        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n============================");
            System.out.println("🚖 TAXI BOOKING SYSTEM MENU");
            System.out.println("============================");
            System.out.println("1. Book Taxi");
            System.out.println("2. Display All Taxi Details");
            System.out.println("3. Display All Bookings");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Customer ID: ");
                    int customerId = sc.nextInt();

                    System.out.print("Enter Pickup Point (A-F): ");
                    char from = sc.next().toUpperCase().charAt(0);
                    while (!Customer.isValidPoint(from)) {
                        System.out.print("Invalid point! Please enter again (A-F): ");
                        from = sc.next().toUpperCase().charAt(0);
                    }
                    System.out.print("Enter Drop Point (A-F): ");
                    char to = sc.next().toUpperCase().charAt(0);
                    while (!Customer.isValidPoint(to)) {
                        System.out.print("Invalid point! Please enter again (A-F): ");
                        to = sc.next().toUpperCase().charAt(0);
                    }


                    System.out.print("Enter Pickup Time (hour): ");
                    int pickupTime = sc.nextInt();

                    if (from == to) {
                        System.out.println("❌ Pickup and Drop points cannot be the same.");
                        break;
                    }

                    Customer customer = new Customer(customerId, from, to, pickupTime);;
                    List<Taxi> allTaxis = taxiManager.getAllTaxis();

                    Booking booking = bookingService.bookTaxi(allTaxis, customer);

                    if (booking != null) {
                        System.out.printf("✅ Taxi can be allotted.%nTaxi-%d is allotted.%n",
                                booking.getTaxiID());
                    }
                }

                case 2 -> displayService.displayAllTaxis();

                case 3 -> displayService.displayTaxiEarnings();

                case 4 -> {
                    System.out.println("👋 Thank you for using the Taxi Booking System!");
                    sc.close();
                    return;
                }

                default -> System.out.println("❌ Invalid choice! Please try again.");
            }
        }
    }
}
