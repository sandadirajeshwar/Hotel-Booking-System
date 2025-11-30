package com.hotelBooking;

import java.util.List;

public class BookingService {

    private BookingDAO bookingDAO = new BookingDAOImpl();
    public boolean addBooking(Booking b) {

        if (b.getBookingId() <= 0) {
            System.out.println("❌ Invalid Booking ID");
            return false;
        }

        if (b.getCustomerName() == null || b.getCustomerName().trim().isEmpty()) {
            System.out.println("❌ Customer name cannot be empty.");
            return false;
        }

        if (b.getRoomNumber() <= 0) {
            System.out.println("❌ Room number must be positive.");
            return false;
        }

        if (b.getRoomType() == null || b.getRoomType().trim().isEmpty()) {
            System.out.println("❌ Room type is required.");
            return false;
        }

        if (b.getAmount() <= 0) {
            System.out.println("❌ Amount must be positive.");
            return false;
        }

        if (b.getStatus() == null || b.getStatus().trim().isEmpty()) {
            System.out.println("❌ Status is required.");
            return false;
        }

        return bookingDAO.addBooking(b);
    }

    // ✅ Update Booking (validation)
    public boolean updateBooking(Booking b) {

        if (b.getBookingId() <= 0) {
            System.out.println("❌ Invalid Booking ID");
            return false;
        }

        return bookingDAO.updateBooking(b);
    }

    // ✅ Delete Booking (simple validation)
    public boolean deleteBooking(int bookingId) {
        if (bookingId <= 0) {
            System.out.println("❌ Invalid Booking ID");
            return false;
        }
        return bookingDAO.deleteBooking(bookingId);
    }

    // 🔍 Get booking by ID
    public Booking getBookingById(int bookingId) {
        if (bookingId <= 0) {
            System.out.println("❌ Invalid Booking ID");
            return null;
        }
        return bookingDAO.getBookingById(bookingId);
    }

    // 📜 Get all bookings (no validation needed)
    public List<Booking> getAllBookings() {
        return bookingDAO.getAllBookings();
    }
}
