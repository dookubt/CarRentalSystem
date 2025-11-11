/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import DAO.CarDAO;
import DAO.RentalDAO;
import Model.Car;
import Model.Rental;
import Model.User;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.sql.Date;

/**
 *
 * @author phida
 */
public class BookingService {
    private final int DAY_MAX = 7; 
    
    private RentalDAO rdao;
    private CarDAO cdao;

    public BookingService() {
        this.rdao = new RentalDAO();
        this.cdao = new CarDAO();
    }
    

    public String validateBookingDates(LocalDate startDate, LocalDate endDate) {
        LocalDate today = LocalDate.now();

        if (startDate.isBefore(today)) {
            return "Ngày bắt đầu không được nhỏ hơn ngày hiện tại.";
        } else if (startDate.isAfter(today.plusDays(3))) {
            return "Ngày bắt đầu không được lớn hơn ngày hiện tại quá 3 ngày.";
        } else if (startDate.isAfter(endDate)) {
            return "Ngày bắt đầu không được lớn hơn ngày kết thúc.";
        } else if (ChronoUnit.DAYS.between(startDate, endDate) > DAY_MAX) {
            return "Khoảng cách giữa ngày bắt đầu và ngày kết thúc không được vượt quá " + DAY_MAX + " ngày.";
        }
        
        return null;
    }


    public void processBooking(int carId, User acc, LocalDate startDate, LocalDate endDate, Car a) throws Exception {
        
        Date end = Date.valueOf(endDate);
        Date start = Date.valueOf(startDate);
        long days = ChronoUnit.DAYS.between(startDate, endDate);
        double totalAmount = days * a.getDailyRate();
        String status = "Pending";
        Rental b = new Rental(carId, acc.getUserId(), start, end, totalAmount, status);
        
        RentalDAO rdao = new RentalDAO();
        CarDAO cdao = new CarDAO();
        
        rdao.addRental(b);
        cdao.updateCarStatus(carId, "Rented");
    }
}
