package model;

import java.util.Date;

public class Booking {

    private int bookingId;

    private int carId;

    private int customerId;

    // DATABASE:
    // pickup_date
    private Date startDate;

    // DATABASE:
    // return_date
    private Date endDate;

    // DATABASE:
    // total_amount
    private double totalCost;

    private String status;

    // EXTRA FIELDS FOR TABLE DISPLAY

    private String carModel;

    private String customerName;

    // ================= DEFAULT CONSTRUCTOR =================

    public Booking() {
    }

    // ================= PARAMETERIZED CONSTRUCTOR =================

    public Booking(
            int bookingId,
            int carId,
            int customerId,
            Date startDate,
            Date endDate,
            double totalCost,
            String status
    ) {

        this.bookingId = bookingId;

        this.carId = carId;

        this.customerId = customerId;

        this.startDate = startDate;

        this.endDate = endDate;

        this.totalCost = totalCost;

        this.status = status;
    }

    // ================= GETTERS & SETTERS =================

    public int getBookingId() {

        return bookingId;
    }

    public void setBookingId(int bookingId) {

        this.bookingId = bookingId;
    }

    public int getCarId() {

        return carId;
    }

    public void setCarId(int carId) {

        this.carId = carId;
    }

    public int getCustomerId() {

        return customerId;
    }

    public void setCustomerId(int customerId) {

        this.customerId = customerId;
    }

    public Date getStartDate() {

        return startDate;
    }

    public void setStartDate(Date startDate) {

        this.startDate = startDate;
    }

    public Date getEndDate() {

        return endDate;
    }

    public void setEndDate(Date endDate) {

        this.endDate = endDate;
    }

    public double getTotalCost() {

        return totalCost;
    }

    public void setTotalCost(double totalCost) {

        this.totalCost = totalCost;
    }

    public String getStatus() {

        return status;
    }

    public void setStatus(String status) {

        this.status = status;
    }

    public String getCarModel() {

        return carModel;
    }

    public void setCarModel(String carModel) {

        this.carModel = carModel;
    }

    public String getCustomerName() {

        return customerName;
    }

    public void setCustomerName(String customerName) {

        this.customerName = customerName;
    }

    // ================= toString =================

    @Override
    public String toString() {

        return "Booking{" +
                "bookingId=" + bookingId +
                ", carId=" + carId +
                ", customerId=" + customerId +
                ", startDate=" + startDate +
                ", endDate=" + endDate +
                ", totalCost=" + totalCost +
                ", status='" + status + '\'' +
                '}';
    }
}