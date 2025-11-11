/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author phida
 */
public class Invoice {
    private int invoiceId;
    private int rentalId;
    private double amount;
    private java.sql.Date invoiceDate;
    private String status; // pending, paid, failed

    public Invoice() {}

    public Invoice(int invoiceId, int rentalId, double amount, java.sql.Date invoiceDate, String status) {
        this.invoiceId = invoiceId;
        this.rentalId = rentalId;
        this.amount = amount;
        this.invoiceDate = invoiceDate;
        this.status = status;
    }

    public int getInvoiceId() { return invoiceId; }
    public void setInvoiceId(int invoiceId) { this.invoiceId = invoiceId; }
    public int getRentalId() { return rentalId; }
    public void setRentalId(int rentalId) { this.rentalId = rentalId; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public java.sql.Date getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(java.sql.Date invoiceDate) { this.invoiceDate = invoiceDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
