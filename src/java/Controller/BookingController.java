/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package Controller;

import DAO.CarDAO;
import DAO.RentalDAO;
import Model.Car;
import Model.Rental;
import Model.User;
import Service.BookingService;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;

/**
 *
 * @author phida
 */
public class BookingController extends HttpServlet {
    private BookingService bookingService = new BookingService();
    private CarDAO carDAO = new CarDAO();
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
            out.println("<title>Servlet BookingController aaaaaaaaa</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet BookingController at " + request.getContextPath() + "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
@Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String startStr = request.getParameter("startDate");
        String endStr = request.getParameter("endDate");
        int carId = Integer.parseInt(request.getParameter("carId"));
        String error = null;
        LocalDate startDate = null;
        LocalDate endDate = null; 
        
        try {
            startDate = LocalDate.parse(startStr);
            endDate = LocalDate.parse(endStr);
        } catch (DateTimeParseException e) {
            e.printStackTrace();
            request.setAttribute("error", "Ngày không hợp lệ");
            request.getRequestDispatcher("view/Booking.jsp").forward(request, response);
            return;
        }

        error = bookingService.validateBookingDates(startDate, endDate);

        Car a = carDAO.getCarById(carId);

        if (error != null) {
            request.setAttribute("error", error);
        } else {
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("account") == null) {
                request.setAttribute("error", "You have to login first");
                request.getRequestDispatcher("view/login.jsp").forward(request, response);
                return;
            }
            
            User acc = (User) session.getAttribute("account");
            
            try {
                bookingService.processBooking(carId, acc, startDate, endDate, a);
               
                String success = "Thuê thành công";
                request.setAttribute("success", success);
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("error", "Thuê xe thất bại! Lỗi: " + e.getMessage());
            }
        }

        request.setAttribute("n", a);
        request.getRequestDispatcher("view/CarDetail.jsp").forward(request, response);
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
