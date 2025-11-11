/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Dal.DBContext;
import Model.Invoice;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author phida
 */
public class InvoiceDAO extends DBContext{
     public List<Invoice> getAllInvoices() {
        List<Invoice> invoices = new ArrayList<>();
        String sql = "SELECT invoice_id, rental_id, amount, invoice_date, status FROM Invoice";
        try (
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Invoice invoice = new Invoice(
                    rs.getInt("invoice_id"),
                    rs.getInt("rental_id"),
                    rs.getDouble("amount"),
                    rs.getDate("invoice_date"),
                    rs.getString("status")
                );
                invoices.add(invoice);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return invoices;
    }

    public Invoice getInvoiceById(int invoiceId) {
        String sql = "SELECT invoice_id, rental_id, amount, invoice_date, status FROM Invoice WHERE invoice_id = ?";
        try (
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, invoiceId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Invoice(
                        rs.getInt("invoice_id"),
                        rs.getInt("rental_id"),
                        rs.getDouble("amount"),
                        rs.getDate("invoice_date"),
                        rs.getString("status")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return null;
    }

    public void addInvoice(Invoice invoice) {
        String sql = "INSERT INTO Invoice (rental_id, amount, invoice_date, status) VALUES (?, ?, ?, ?)";
        try (
             PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, invoice.getRentalId());
            ps.setDouble(2, invoice.getAmount());
            ps.setDate(3, invoice.getInvoiceDate());
            ps.setString(4, invoice.getStatus());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
