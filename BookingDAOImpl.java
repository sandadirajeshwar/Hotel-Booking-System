package com.hotelBooking;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookingDAOImpl implements BookingDAO {

    @Override
    public boolean addBooking(Booking b) {
        String query = "INSERT INTO bookings(bookingId, customerName, roomNumber, roomType, checkInDate, checkOutDate, amount, status) VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, b.getBookingId());
            ps.setString(2, b.getCustomerName());
            ps.setInt(3, b.getRoomNumber());
            ps.setString(4, b.getRoomType());
            ps.setString(5, b.getCheckInDate());
            ps.setString(6, b.getCheckOutDate());
            ps.setDouble(7, b.getAmount());
            ps.setString(8, b.getStatus());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Booking getBookingById(int bookingId) {
        String query = "SELECT * FROM bookings WHERE bookingId = ?";
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, bookingId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Booking(
                        rs.getInt("bookingId"),
                        rs.getString("customerName"),
                        rs.getInt("roomNumber"),
                        rs.getString("roomType"),
                        rs.getString("checkInDate"),
                        rs.getString("checkOutDate"),
                        rs.getDouble("amount"),
                        rs.getString("status")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Booking> getAllBookings() {
        List<Booking> list = new ArrayList<>();
        String query = "SELECT * FROM bookings";

        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Booking b = new Booking(
                        rs.getInt("bookingId"),
                        rs.getString("customerName"),
                        rs.getInt("roomNumber"),
                        rs.getString("roomType"),
                        rs.getString("checkInDate"),
                        rs.getString("checkOutDate"),
                        rs.getDouble("amount"),
                        rs.getString("status")
                );
                list.add(b);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public boolean updateBooking(Booking b) {
        String query = "UPDATE bookings SET customerName = ?, roomNumber = ?, roomType = ?, checkInDate = ?, checkOutDate = ?, amount = ?, status = ? WHERE bookingId = ?";
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, b.getCustomerName());
            ps.setInt(2, b.getRoomNumber());
            ps.setString(3, b.getRoomType());
            ps.setString(4, b.getCheckInDate());
            ps.setString(5, b.getCheckOutDate());
            ps.setDouble(6, b.getAmount());
            ps.setString(7, b.getStatus());
            ps.setInt(8, b.getBookingId());

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public boolean deleteBooking(int bookingId) {
        String query = "DELETE FROM bookings WHERE bookingId = ?";
        try {
            Connection connection = DBUtil.getConnection();
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, bookingId);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
