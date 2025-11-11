/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.sql.Date;

/**
 *
 * @author phida
 */
public class Rental {
    private int bookingId;
    private int carId;
    private int customerId;
    private java.sql.Date startDate;
    private java.sql.Date endDate;
    private double totalAmount;
    private String status; // pending, completed, cancelled

    private User user; // Thay cho customerId
    private Car car;
    
    public Rental() {}

    public Rental(int carId, int customerId, Date startDate, Date endDate, double totalAmount, String status) {
        this.carId = carId;
        this.customerId = customerId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public Rental(int bookingId, int carId, int customerId, Date startDate, Date endDate, double totalAmount, String status) {
        this.bookingId = bookingId;
        this.carId = carId;
        this.customerId = customerId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public Rental(int bookingId, int carId, int customerId, Date startDate, Date endDate, double totalAmount, String status, User user, Car car) {
        this.bookingId = bookingId;
        this.carId = carId;
        this.customerId = customerId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalAmount = totalAmount;
        this.status = status;
        this.user = user;
        this.car = car;
    }
    
    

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

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Car getCar() {
        return car;
    }

    public void setCar(Car car) {
        this.car = car;
    }

    @Override
    public String toString() {
        return "Rental{" + "bookingId=" + bookingId + ", carId=" + carId + ", customerId=" + customerId + ", startDate=" + startDate + ", endDate=" + endDate + ", totalAmount=" + totalAmount + ", status=" + status + '}';
    }


}
