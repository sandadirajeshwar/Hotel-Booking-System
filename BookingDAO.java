package com.hotelBooking;

import java.util.List;

public interface BookingDAO {

    boolean addBooking(Booking b);

    Booking getBookingById(int bookingId);

    List<Booking> getAllBookings();

    boolean updateBooking(Booking b);

    boolean deleteBooking(int bookingId);
}

