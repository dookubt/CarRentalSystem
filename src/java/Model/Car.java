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
public class Car {
    private int carId;
    private User userId;
    private Model modelId;
    private double dailyRate;
    private String status; // available, rented
    private String description;
    private String image_url;
    private String licensePlate;

    private Date endDate;

    public Car() {
    }

    public Car(int carId, User userId, Model modelId, double dailyRate, String status, String description, String image_url, String licensePlate) {
        this.carId = carId;
        this.userId = userId;
        this.modelId = modelId;
        this.dailyRate = dailyRate;
        this.status = status;
        this.description = description;
        this.image_url = image_url;
        this.licensePlate = licensePlate;
    }

    public Car(int carId, User userId, Model modelId, double dailyRate, String status, String description, String image_url, String licensePlate, Date endDate) {
        this.carId = carId;
        this.userId = userId;
        this.modelId = modelId;
        this.dailyRate = dailyRate;
        this.status = status;
        this.description = description;
        this.image_url = image_url;
        this.licensePlate = licensePlate;
        this.endDate = endDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
    
   
    

    public int getCarId() {
        return carId;
    }

    public void setCarId(int carId) {
        this.carId = carId;
    }

    public User getUserId() {
        return userId;
    }

    public void setUserId(User userId) {
        this.userId = userId;
    }

    public Model getModelId() {
        return modelId;
    }

    public void setModelId(Model modelId) {
        this.modelId = modelId;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage_url() {
        return image_url;
    }

    public void setImage_url(String image_url) {
        this.image_url = image_url;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public void setLicensePlate(String licensePlate) {
        this.licensePlate = licensePlate;
    }

    @Override
    public String toString() {
        return "Car{" + "carId=" + carId + ", userId=" + userId + ", modelId=" + modelId + ", dailyRate=" + dailyRate + ", status=" + status + ", description=" + description + ", image_url=" + image_url + ", licensePlate=" + licensePlate + ", endDate=" + endDate + '}';
    }

 
    
    
  
}
