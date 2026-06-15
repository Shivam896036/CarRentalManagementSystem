package dao;

import config.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DashboardDAO {

    public static int getTotalCarsCount() {
        return getCount("SELECT COUNT(*) FROM Car");
    }

    public static int getTotalCustomersCount() {
        return getCount("SELECT COUNT(*) FROM Customer");
    }

    public static int getTotalBookingsCount() {
        return getCount("SELECT COUNT(*) FROM Booking");
    }

    public static double getTotalRevenue() {
        double revenue = 0;

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT ISNULL(SUM(total_amount), 0) FROM Booking";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                revenue = rs.getDouble(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return revenue;
    }

    private static int getCount(String sql) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }
}