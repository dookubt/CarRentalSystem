/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.RentalDAO;
import Model.Rental;
import Model.User;
import Service.RentalFormService;
import java.io.IOException;
import java.sql.SQLException;

import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.List;

/**
 *
 * @author phida
 */
public class RentalFormController extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet RentalFormController</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet RentalFormController at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    private RentalDAO rentalDAO;

    private RentalFormService rentalService; // <-- 5. Thành Service

    @Override
    public void init() {
        // rentalDAO = new RentalDAO(); // <-- 6. Đổi DAO
        rentalService = new RentalFormService(); // <-- 6. Thành Service
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("account") == null) {
            response.sendRedirect("view/loginCar.jsp");
            return;
        }
        
        User owner = (User) session.getAttribute("account");
        int ownerId = owner.getUserId();

        int currentPage = 1;
        // int pageSize = 10; // (Đã chuyển vào Service)
        if (request.getParameter("page") != null) {
            currentPage = Integer.parseInt(request.getParameter("page"));
        }
        
        // --- 7. GỌI SERVICE ---
        // (Logic nghiệp vụ đã được chuyển đi)
        List<Rental> rentalList = rentalService.getRentalsForOwner(ownerId, currentPage);
        int totalPages = rentalService.getTotalPagesForOwner(ownerId);
        // --- KẾT THÚC GỌI SERVICE ---

        request.setAttribute("rentalList", rentalList);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("currentPage", currentPage);

        request.getRequestDispatcher("view/manageRental.jsp").forward(request, response);
    }

    /**
     * HÀM POST: Dùng để XỬ LÝ các hành động (Confirm, Cancel).
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");

        if ("updateStatus".equals(action)) {
            try {
                int bookingId = Integer.parseInt(request.getParameter("bookingId"));
                String newStatus = request.getParameter("status");

                // --- 8. GỌI SERVICE ---
                rentalService.updateRentalStatus(bookingId, newStatus);
                // --- KẾT THÚC GỌI SERVICE ---
                
                request.getSession().setAttribute("message", "Status updated successfully.");
            } catch (NumberFormatException e) {
                request.getSession().setAttribute("message", "Invalid rental ID.");
            } catch (SQLException e) {
                request.getSession().setAttribute("message", "Database error: " + e.getMessage());
            }
        }
        
        // Giữ nguyên logic redirect của bạn
        response.sendRedirect(request.getContextPath() + "/RentalFormController");
    }
    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
