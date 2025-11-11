/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Dal.DBContext;
import Model.Car;
import Model.Rental;
import Model.User;
import Model.Model;

/**
 *
 * @author phida
 */
public class RentalDAO extends DBContext{
      public List<Rental> getAllRentals() {
        List<Rental> rentals = new ArrayList<>();
        String sql = "SELECT bookingid, customerId, carId, startdate, enddate, total_amount, status FROM Rental";
        try (
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Rental rental = new Rental(
                    rs.getInt("bookingid"),
                    rs.getInt("carid"),
                    rs.getInt("customerid"),
                    rs.getDate("startdate"),
                    rs.getDate("enddate"),
                    rs.getDouble("total_amount"),
                    rs.getString("status")
                );
                rentals.add(rental);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return rentals;
    }

    public Rental getRentalById(int rentalId) {
        String sql = "SELECT customerid, carid, startdate, enddate, total_amount, status FROM Rental WHERE bookingid = ?";
        try (
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, rentalId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Rental(
                        rs.getInt("customerid"),
                        rs.getInt("carid"),
                        rs.getDate("startdate"),
                        rs.getDate("enddate"),
                        rs.getDouble("total_amount"),
                        rs.getString("status")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }

    public void addRental(Rental rental) {
        String sql = "INSERT INTO Rental (carid, customerid, startdate, enddate, total_amount, status) VALUES (?, ?, ?, ?, ?, ?)";
        try (
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, rental.getCarId());
            ps.setInt(2, rental.getCustomerId());
            ps.setDate(3, rental.getStartDate());
            ps.setDate(4, rental.getEndDate());
            ps.setDouble(5, rental.getTotalAmount());
            ps.setString(6, rental.getStatus());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    
    
    public int getTotalRentalCountByOwner(int ownerId) {
        String sql = "SELECT COUNT(DISTINCT r.BookingID) " +
                     "FROM rental r " +
                     "JOIN Car c ON r.CarID = c.CarID " +
                     "WHERE c.UserID = ?"; // Lọc theo ID của chủ xe
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, ownerId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * Lấy danh sách Rental chi tiết (đã JOIN) cho một trang cụ thể
     * VÀ lọc theo chủ xe (CarOwner).
     * @param ownerId ID của chủ xe (lấy từ session)
     * @param pageNumber Trang hiện tại
     * @param pageSize Số mục mỗi trang
     * @return List<Rental>
     */
    public List<Rental> getPaginatedRentalsByOwner(int ownerId, int pageNumber, int pageSize) {
        List<Rental> list = new ArrayList<>();
        
        // Câu query JOIN 4 bảng, lọc theo Car.UserID (ownerId)
        String sql = "SELECT " +
            "r.BookingID, r.Startdate, r.Enddate, r.Total_amount, r.Status, " +
            "r.CustomerID, r.CarID, " + // Lấy cả các ID
            "c.image_url, " + // Từ bảng Car
            "m.Brand, m.ModelName, " + // Từ bảng Model
            "u.fullname " + // Từ bảng User (khách hàng)
            "FROM rental r " +
            "JOIN [User] u ON r.CustomerID = u.UserID " + // JOIN khách hàng
            "JOIN Car c ON r.CarID = c.CarID " + // JOIN xe
            "JOIN Model m ON c.ModelID = m.ModelID " + // JOIN model
            "WHERE c.UserID = ? " + // Lọc theo chủ xe
            "ORDER BY r.Startdate DESC " + // Sắp xếp theo ngày mới nhất
            "OFFSET ? ROWS FETCH NEXT ? ROWS ONLY";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            
            int offset = (pageNumber - 1) * pageSize;
            ps.setInt(1, ownerId); // Tham số 1: ownerId
            ps.setInt(2, offset);  // Tham số 2: offset
            ps.setInt(3, pageSize); // Tham số 3: pageSize
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    // 1. Tạo đối tượng Khách hàng (User)
                    User user = new User();
                    user.setUserId(rs.getInt("CustomerID"));
                    user.setFullname(rs.getString("fullname"));

                    // 2. Tạo đối tượng Model
                    Model model = new Model();
                    model.setBrand(rs.getString("Brand"));
                    model.setModelName(rs.getString("ModelName"));

                    // 3. Tạo đối tượng Car
                    Car car = new Car();
                    car.setCarId(rs.getInt("CarID")); // Dùng cả ID
                    car.setImage_url(rs.getString("image_url"));
                    car.setModelId(model); // Gán Model vào Car

                    // 4. Tạo đối tượng Rental
                    Rental rental = new Rental();
                    rental.setBookingId(rs.getInt("BookingID")); // Đổi tên: get/setBookingId
                    rental.setStartDate(rs.getDate("Startdate"));
                    rental.setEndDate(rs.getDate("Enddate"));
                    rental.setTotalAmount(rs.getDouble("Total_amount"));
                    rental.setStatus(rs.getString("Status"));
                    
                    // Gán cả ID (giống file Model của bạn)
                    rental.setCarId(rs.getInt("CarID"));
                    rental.setCustomerId(rs.getInt("CustomerID"));
                    
                    // Gán cả đối tượng (để JSP hiển thị)
                    rental.setUser(user);
                    rental.setCar(car);

                    list.add(rental);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Cập nhật trạng thái của một đơn thuê (Pending -> Confirmed/Cancelled).
     */
    public void updateRentalStatus(int bookingId, String newStatus) throws SQLException {
        String sql = "UPDATE rental SET Status = ? WHERE BookingID = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, newStatus);
            ps.setInt(2, bookingId);
            ps.executeUpdate();
            connection.commit(); 
        } catch (SQLException e) {
            connection.rollback(); 
            e.printStackTrace();
            throw e; 
        }
    }
    
    
    public static void main(String[] args) {
        RentalDAO dao = new RentalDAO();
      List<Rental> list = dao.getAllRentals();
        for (Rental c : list) {
            System.out.println(c);
    }
        System.out.println(dao.getRentalById(1));
    }
}

 
        