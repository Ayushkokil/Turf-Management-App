package com.example.sportinggo;

public class BookingDetails {
    private String userName;
    private String userNumber;
    private String bookingTime;
    private String bookingDate;
    private String paymentStatus;

    // Default constructor required for Firebase
    public BookingDetails() {
    }

    // Constructor with parameters
    public BookingDetails(String userName, String userNumber, String bookingTime, String bookingDate, String paymentStatus) {
        this.userName = userName;
        this.userNumber = userNumber;
        this.bookingTime = bookingTime;
        this.bookingDate = bookingDate;
        this.paymentStatus = paymentStatus;
    }

    // Getter and Setter methods
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserNumber() {
        return userNumber;
    }

    public void setUserNumber(String userNumber) {
        this.userNumber = userNumber;
    }

    public String getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(String bookingTime) {
        this.bookingTime = bookingTime;
    }

    public String getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(String bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
}
