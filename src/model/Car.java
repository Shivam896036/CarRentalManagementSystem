package model;

public class Car {

    private int carId;
    private String brand;
    private String model;
    private String number;
    private double pricePerDay;
    private boolean available;

    public Car() {}

    public Car(int carId, String brand, String model, String number, double pricePerDay, boolean available) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.number = number;
        this.pricePerDay = pricePerDay;
        this.available = available;
    }

    // Getters & Setters
    public int getCarId() { return carId; }
    public void setCarId(int carId) { this.carId = carId; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    public double getPricePerDay() { return pricePerDay; }
    public void setPricePerDay(double pricePerDay) { this.pricePerDay = pricePerDay; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}