package dao;

import config.DBConnection;
import model.Booking;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    // ================= ADD BOOKING =================
    public static boolean addBooking(Booking booking) {
        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            String bookingSql = "INSERT INTO Booking(pickup_date, return_date, total_amount, status, customer_id, car_id) VALUES(?,?,?,?,?,?)";
            PreparedStatement psBooking = con.prepareStatement(bookingSql);
            psBooking.setDate(1, new java.sql.Date(booking.getStartDate().getTime()));
            psBooking.setDate(2, new java.sql.Date(booking.getEndDate().getTime()));
            psBooking.setDouble(3, booking.getTotalCost());
            psBooking.setString(4, booking.getStatus());
            psBooking.setInt(5, booking.getCustomerId());
            psBooking.setInt(6, booking.getCarId());

            int bookingResult = psBooking.executeUpdate();

            String carSql = "UPDATE Car SET available = 0 WHERE car_id = ?";
            PreparedStatement psCar = con.prepareStatement(carSql);
            psCar.setInt(1, booking.getCarId());

            int carResult = psCar.executeUpdate();

            if (bookingResult > 0 && carResult > 0) {
                con.commit();
                return true;
            } else {
                con.rollback();
            }
        } catch (Exception e) {
            try {
                if (con != null) con.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    // ================= GET ALL BOOKINGS =================
    public static List<Booking> getAllBookings() {
        List<Booking> list = new ArrayList<>();
        String sql = "SELECT b.*, c.brand + ' ' + c.model AS car_model, cust.name AS customer_name " +
                     "FROM Booking b " +
                     "JOIN Car c ON b.car_id = c.car_id " +
                     "JOIN Customer cust ON b.customer_id = cust.customer_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Booking b = new Booking();
                b.setBookingId(rs.getInt("booking_id"));
                b.setCarId(rs.getInt("car_id"));
                b.setCustomerId(rs.getInt("customer_id"));
                b.setStartDate(rs.getDate("pickup_date"));
                b.setEndDate(rs.getDate("return_date"));
                b.setTotalCost(rs.getDouble("total_amount"));
                b.setStatus(rs.getString("status"));
                b.setCarModel(rs.getString("car_model"));
                b.setCustomerName(rs.getString("customer_name"));
                list.add(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================= UPDATE BOOKING (NEW ADDED) =================
    public static boolean updateBooking(Booking booking) {
        String sql = "UPDATE Booking SET car_id=?, customer_id=?, pickup_date=?, return_date=?, total_amount=?, status=? WHERE booking_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, booking.getCarId());
            ps.setInt(2, booking.getCustomerId());
            ps.setDate(3, new java.sql.Date(booking.getStartDate().getTime()));
            ps.setDate(4, new java.sql.Date(booking.getEndDate().getTime()));
            ps.setDouble(5, booking.getTotalCost());
            ps.setString(6, booking.getStatus());
            ps.setInt(7, booking.getBookingId());

            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= DELETE BOOKING (NEW ADDED) =================
    public static boolean deleteBooking(int bookingId) {
        Connection con = null;
        try {
            con = DBConnection.getConnection();
            con.setAutoCommit(false);

            // Pehle gaadi ko wapas available (1) karo delete karne se pehle
            int carId = -1;
            String getCarSql = "SELECT car_id FROM Booking WHERE booking_id = ?";
            try (PreparedStatement psGet = con.prepareStatement(getCarSql)) {
                psGet.setInt(1, bookingId);
                try (ResultSet rs = psGet.executeQuery()) {
                    if (rs.next()) {
                        carId = rs.getInt("car_id");
                    }
                }
            }

            String deleteSql = "DELETE FROM Booking WHERE booking_id = ?";
            PreparedStatement psDelete = con.prepareStatement(deleteSql);
            psDelete.setInt(1, bookingId);
            int deleteResult = psDelete.executeUpdate();

            int carResult = 1; // Default true agar koi car na mile
            if (carId != -1) {
                String updateCarSql = "UPDATE Car SET available = 1 WHERE car_id = ?";
                PreparedStatement psCar = con.prepareStatement(updateCarSql);
                psCar.setInt(1, carId);
                carResult = psCar.executeUpdate();
            }

            if (deleteResult > 0 && carResult > 0) {
                con.commit();
                return true;
            } else {
                con.rollback();
            }
        } catch (Exception e) {
            try {
                if (con != null) con.rollback();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        } finally {
            try {
                if (con != null) con.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    // ================= CANCEL BOOKING =================
    public static boolean cancelBooking(int bookingId) {
        return deleteBooking(bookingId); // Dono ka kaam same hai (car free karna aur booking hatana)
    }
}