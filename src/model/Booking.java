/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Nitro 5
 */
public class Booking {
    private int bookingId;
    private int customerId;
    private String roomNo;
    private int days;
    private double totalCharge;
 
    public Booking(){}

    public Booking(int bookingId, int customerId, String roomNo, int days, double totalCharge) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.roomNo = roomNo;
        this.days = days;
        this.totalCharge = totalCharge;
    }

    public int getBookinId() {
        return bookingId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public String getRoomNo() {
        return roomNo;
    }

    public int getDays() {
        return days;
    }

    public double getTotalCharge() {
        return totalCharge;
    }

    public void setBookinId(int bookinId) {
        this.bookingId = bookinId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public void setTotalCharge(double totalCharge) {
        this.totalCharge = totalCharge;
    }
    
    
}
