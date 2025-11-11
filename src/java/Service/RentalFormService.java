package Service;

import DAO.RentalDAO;
import Model.Rental;
import java.util.List;
import java.sql.SQLException;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author phida
 */
public class RentalFormService {
    private RentalDAO rentalDAO = new RentalDAO();
    private final int PAGE_SIZE = 10; // Hằng số (business logic)



    /**
     * Lấy danh sách Rental (đã phân trang) cho một chủ xe cụ thể.
     * (Logic được chuyển từ doGet)
     */
    public List<Rental> getRentalsForOwner(int ownerId, int currentPage) {
        return rentalDAO.getPaginatedRentalsByOwner(ownerId, currentPage, PAGE_SIZE);
    }

    /**

     */
    public int getTotalPagesForOwner(int ownerId) {
        int totalRentals = rentalDAO.getTotalRentalCountByOwner(ownerId);
        return (int) Math.ceil((double) totalRentals / PAGE_SIZE);
    }


    public void updateRentalStatus(int bookingId, String newStatus) throws SQLException {
        rentalDAO.updateRentalStatus(bookingId, newStatus);
    }
}
