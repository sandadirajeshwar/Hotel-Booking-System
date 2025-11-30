package com.hotelBooking;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        BookingService bookingService = new BookingService();

        int choice = 0;

        do {
            System.out.println("\n===== HOTEL BOOKING SYSTEM =====");
            System.out.println("1. Add Booking");
            System.out.println("2. Update Booking");
            System.out.println("3. Delete Booking");
            System.out.println("4. View Booking By ID");
            System.out.println("5. View All Bookings");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("❌ Please enter numbers only.");
                scanner.nextLine(); // clear wrong input
                continue;
            }

            switch (choice) {

                case 1:
                    // 👉 Add Booking
                    System.out.println("\n--- Add Booking ---");
                    System.out.print("Enter Booking ID: ");
                    int bookingId = scanner.nextInt();
                    scanner.nextLine(); // consume leftover new line

                    System.out.print("Enter Customer Name: ");
                    String customerName = scanner.nextLine();

                    System.out.print("Enter Room Number: ");
                    int roomNumber = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Room Type: ");
                    String roomType = scanner.nextLine();

                    System.out.print("Enter Check-In Date (YYYY-MM-DD): ");
                    String checkInDate = scanner.nextLine();

                    System.out.print("Enter Check-Out Date (YYYY-MM-DD): ");
                    String checkOutDate = scanner.nextLine();

                    System.out.print("Enter Amount: ");
                    double amount = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Enter Status (Booked/Cancelled): ");
                    String status = scanner.nextLine();

                    Booking newBooking = new Booking(bookingId, customerName, roomNumber, roomType,
                            checkInDate, checkOutDate, amount, status);

                    if (bookingService.addBooking(newBooking)) {
                        System.out.println("✅ Booking added successfully.");
                    } else {
                        System.out.println("❌ Failed to add booking.");
                    }
                    break;

                case 2:
                    // 👉 Update Booking
                    System.out.println("\n--- Update Booking ---");
                    System.out.print("Enter Booking ID to update: ");
                    int upBookingId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String upCustomerName = scanner.nextLine();

                    System.out.print("Enter Room Number: ");
                    int upRoomNumber = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Room Type: ");
                    String upRoomType = scanner.nextLine();

                    System.out.print("Enter Check-In Date (YYYY-MM-DD): ");
                    String upCheckInDate = scanner.nextLine();

                    System.out.print("Enter Check-Out Date (YYYY-MM-DD): ");
                    String upCheckOutDate = scanner.nextLine();

                    System.out.print("Enter Amount: ");
                    double upAmount = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Enter Status (Booked/Cancelled): ");
                    String upStatus = scanner.nextLine();

                    Booking updateBooking = new Booking(upBookingId, upCustomerName, upRoomNumber, upRoomType,
                            upCheckInDate, upCheckOutDate, upAmount, upStatus);

                    if (bookingService.updateBooking(updateBooking)) {
                        System.out.println("✅ Booking updated successfully.");
                    } else {
                        System.out.println("❌ Failed to update booking.");
                    }
                    break;

                case 3:
                    // 👉 Delete Booking
                    System.out.println("\n--- Delete Booking ---");
                    System.out.print("Enter Booking ID to delete: ");
                    int delBookingId = scanner.nextInt();

                    if (bookingService.deleteBooking(delBookingId)) {
                        System.out.println("✅ Booking deleted successfully.");
                    } else {
                        System.out.println("❌ Failed to delete booking.");
                    }
                    break;

                case 4:
                    // 👉 View Booking By ID
                    System.out.println("\n--- View Booking By ID ---");
                    System.out.print("Enter Booking ID: ");
                    int searchId = scanner.nextInt();

                    Booking booking = bookingService.getBookingById(searchId);
                    if (booking != null) {
                        System.out.println("\nBooking Details:");
                        System.out.println("Booking ID: " + booking.getBookingId());
                        System.out.println("Customer Name: " + booking.getCustomerName());
                        System.out.println("Room Number: " + booking.getRoomNumber());
                        System.out.println("Room Type: " + booking.getRoomType());
                        System.out.println("Check-In Date: " + booking.getCheckInDate());
                        System.out.println("Check-Out Date: " + booking.getCheckOutDate());
                        System.out.println("Amount: " + booking.getAmount());
                        System.out.println("Status: " + booking.getStatus());
                    } else {
                        System.out.println("❌ No booking found with given ID.");
                    }
                    break;

                case 5:
                    // 👉 View All Bookings
                    System.out.println("\n--- All Bookings ---");
                    List<Booking> bookings = bookingService.getAllBookings();

                    if (bookings == null || bookings.isEmpty()) {
                        System.out.println("No bookings found.");
                    } else {
                        for (Booking bk : bookings) {
                            System.out.println("--------------------------");
                            System.out.println("Booking ID: " + bk.getBookingId());
                            System.out.println("Customer Name: " + bk.getCustomerName());
                            System.out.println("Room Number: " + bk.getRoomNumber());
                            System.out.println("Room Type: " + bk.getRoomType());
                            System.out.println("Check-In Date: " + bk.getCheckInDate());
                            System.out.println("Check-Out Date: " + bk.getCheckOutDate());
                            System.out.println("Amount: " + bk.getAmount());
                            System.out.println("Status: " + bk.getStatus());
                        }
                    }
                    break;

                case 6:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }

        } while (choice != 6);

        scanner.close();
    }
}
