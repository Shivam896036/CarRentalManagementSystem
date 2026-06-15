package dao;

import config.DBConnection;
import model.Car;

import java.sql.*;
import java.util.*;

public class CarDAO {

    public static boolean addCar(Car car) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "INSERT INTO Car(brand, model, number, price_per_day, available) VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, car.getBrand());
            ps.setString(2, car.getModel());
            ps.setString(3, car.getNumber());
            ps.setDouble(4, car.getPricePerDay());
            ps.setBoolean(5, car.isAvailable());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    public static List<Car> getAllCars() {

        List<Car> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {

            String sql = "SELECT * FROM Car";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Car c = new Car();

                c.setCarId(rs.getInt("car_id"));
                c.setBrand(rs.getString("brand"));
                c.setModel(rs.getString("model"));
                c.setNumber(rs.getString("number"));
                c.setPricePerDay(rs.getDouble("price_per_day"));
                c.setAvailable(rs.getBoolean("available"));

                list.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ================= 3. UPDATE CAR METHOD =================
    public static boolean updateCar(Car car) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "UPDATE Car SET brand=?, model=?, number=?, price_per_day=?, available=? WHERE car_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, car.getBrand());
            ps.setString(2, car.getModel());
            ps.setString(3, car.getNumber());
            ps.setDouble(4, car.getPricePerDay());
            ps.setBoolean(5, car.isAvailable());
            ps.setInt(6, car.getCarId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // ================= 4. DELETE CAR METHOD =================
    public static boolean deleteCar(int carId) {

        try (Connection con = DBConnection.getConnection()) {

            String sql = "DELETE FROM Car WHERE car_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, carId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}