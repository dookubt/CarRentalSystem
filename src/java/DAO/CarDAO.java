/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Dal.DBContext;
import Model.Car;
import Model.Model;
import Model.User;
import java.sql.Date;

/**
 *
 * @author phida
 */
public class CarDAO extends DBContext{
   

    public List<Car> getAllCars() {
        List<Car> cars = new ArrayList<>();
        String sql = "SELECT * FROM Car";
        try (
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                UserDAO user = new UserDAO();
                ModelDAO model = new ModelDAO();
                
                Car car = new Car(                    
                    rs.getInt("carid"),
                    user.getUserByID(rs.getInt("userId")),
                    model.getModelById(rs.getInt("modelid")),
                    rs.getDouble("dailyrate"),
                    rs.getString("status"),
                    rs.getString("description"),
                    rs.getString("image_url"),
                    rs.getString("licensePlate")
                );
                cars.add(car);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return cars;
    }

    public List<Car> getAllCarDetails() {
        List<Car> carList = new ArrayList<>();
        
        String query = "select c.CarID, c.UserID, c.ModelID, c.DailyRate, " +
                       "c.[Description], c.image_url, c.LicensePlate, c.[Status], " +
                       "m.Brand, m.ModelName, m.[Type], m.[Year] " +
                       "from car c join Model m on c.ModelID = m.ModelID";

        
        try (
             PreparedStatement ps = connection.prepareStatement(query);
             ResultSet rs = ps.executeQuery()
           ) {

            while (rs.next()) {
                
                User user = new User();
                user.setUserId(rs.getInt("userid"));
                
                Model model = new Model();
                model.setModelId(rs.getInt("ModelID")); 
                model.setBrand(rs.getString("Brand"));
                model.setModelName(rs.getString("ModelName"));
                model.setType(rs.getString("Type"));
                model.setYear(rs.getString("Year"));

                Car car = new Car();
                car.setCarId(rs.getInt("CarID"));
                car.setUserId(user); // Foreign key
                car.setModelId(model); // Foreign key
                car.setDailyRate(rs.getDouble("DailyRate"));
                car.setDescription(rs.getString("Description"));
                car.setImage_url(rs.getString("image_url"));
                car.setLicensePlate(rs.getString("LicensePlate"));
                car.setStatus(rs.getString("Status"));

                int id = car.getCarId();
                Date endDate = getNextRentalEndDate(id);
                car.setEndDate(endDate);

                carList.add(car);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }     
        return carList;
    }
    
    public Date getNextRentalEndDate(int carId) {
        String query = "SELECT MAX(r.Enddate) AS NextEndDate " +
                       "FROM rental r " +
                       "WHERE r.CarID = ? " +
                       "  AND r.Enddate > GETDATE() " + 
                       "  AND r.Status IN ('Confirmed', 'Pending')";
        
        try (
             PreparedStatement ps = connection.prepareStatement(query)
            ) {
            ps.setInt(1, carId); 
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {                   
                    return rs.getDate("NextEndDate"); 
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return null; 
    }
    
    
    

   public Car getCarById(int carId) {
    
    // Sửa SQL:
    // 1. Dùng LEFT JOIN để tìm thấy cả xe CHƯA TỪNG được thuê
    // 2. JOIN cả User để lấy thông tin chủ xe
    // 3. Dùng Subquery để lấy NextEndDate (chính xác)
    String sql = "SELECT " +
        "c.CarID, c.UserID, c.ModelID, c.DailyRate, c.[Status], c.[Description], c.image_url, c.LicensePlate, " +
        "m.Brand, m.ModelName, m.[Year], m.[Type], " +  // Lấy cột Model
        "u.fullname, u.email, u.address, " +   // Lấy cột User
        
        // Dùng Subquery để lấy Enddate sắp tới
        "(SELECT MAX(r.Enddate) " +
        " FROM rental r " +
        " WHERE r.CarID = c.CarID " +
        " AND r.Enddate > GETDATE() " + 
        " AND r.Status IN ('Confirmed', 'Pending')) AS NextEndDate " +
        
    "FROM Car c " +
        "LEFT JOIN Model m ON c.ModelID = m.ModelID " + // Dùng LEFT JOIN
        "LEFT JOIN [User] u ON c.UserID = u.UserID " + // Dùng LEFT JOIN
    "WHERE c.CarID = ?"; 

    try (
         PreparedStatement ps = connection.prepareStatement(sql)) {
        
        ps.setInt(1, carId);
        
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next()) { // Bây giờ sẽ tìm thấy xe (ID=6)
                
                // 1. Tạo User từ ResultSet (không cần query lại)
                User user = new User();
                user.setUserId(rs.getInt("UserID"));
                user.setFullname(rs.getString("fullname"));
                user.setEmail(rs.getString("email"));
                user.setAddress(rs.getString("address"));

                // 2. Tạo Model từ ResultSet (không cần query lại)
                Model model = new Model();
                model.setModelId(rs.getInt("ModelID"));
                model.setBrand(rs.getString("Brand"));
                model.setModelName(rs.getString("ModelName"));
                model.setType(rs.getString("Type"));
                model.setYear(rs.getString("Year"));

                // 3. Tạo Car
                Car car = new Car();
                car.setCarId(rs.getInt("CarID"));
                car.setDailyRate(rs.getDouble("DailyRate"));
                car.setStatus(rs.getString("Status"));
                car.setDescription(rs.getString("Description"));
                car.setImage_url(rs.getString("image_url"));
                car.setLicensePlate(rs.getString("LicensePlate"));
                
                // 4. Gán EndDate (từ Subquery)
                // (Hàm này sẽ là setRentalEndDate() như chúng ta làm ở tin nhắn trước)
                car.setEndDate(rs.getDate("NextEndDate"));
                
                // 5. Gán các đối tượng User và Model vào Car
                car.setUserId(user);   
                car.setModelId(model); 

                return car;
            }
        }
    } catch (SQLException e) {
        System.out.println(e);
    }
    return null; // Trả về null nếu không tìm thấy xe
}

    public void addCar(Car car) {
        String sql = "INSERT INTO Cars (userid, modelid, dailyrate, status, description,licensePlate) VALUES (?, ?, ?, ?)";
        try (
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, car.getUserId().getUserId());
            ps.setInt(2, car.getModelId().getModelId());
            ps.setDouble(3, car.getDailyRate());
            ps.setString(4, car.getStatus());
            ps.setString(5, car.getDescription());
            ps.setString(6, car.getImage_url());
            ps.setString(7, car.getLicensePlate());
   
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    
    public void updateCarStatus(int carId, String newStatus) throws SQLException {
        String sql = "UPDATE [dbo].[Car] SET [Status] = ? WHERE [CarID] = ?";
        
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, newStatus);
            ps.setInt(2, carId);
            ps.executeUpdate();
            
        }
    }
    
    public static void main(String[] args) {
        CarDAO dao = new CarDAO();
//        List<Car> list = dao.getAllCarDetails();
//        for (Car c : list) {
//            System.out.println(c);
//        }
        
        System.out.println(dao.getCarById(1));
    }
}
