package com.TicketBooking.Model;

public class MovieId {
    private Long ticketid;
    private String moviename;
    private String customername;
    private String seatnumber;
    private double ticketprice;

    public Long getTicketid() {
        return ticketid;
    }

    public void setTicketid(Long ticketid) {
        this.ticketid = ticketid;
    }

    public String getMoviename() {
        return moviename;
    }

    public void setMoviename(String moviename) {
        this.moviename = moviename;
    }

    public String getCustomername() {
        return customername;
    }

    public void setCustomername(String customername) {
        this.customername = customername;
    }

    public String getSeatnumber() {
        return seatnumber;
    }

    public void setSeatnumber(String seatnumber) {
        this.seatnumber = seatnumber;
    }

    public double getTicketprice() {
        return ticketprice;
    }

    public void setTicketprice(double ticketprice) {
        this.ticketprice = ticketprice;
    }

    public MovieId(Long ticketid, String moviename, String customername,
                   String seatnumber, double ticketprice) {
        this.ticketid = ticketid;
        this.moviename = moviename;
        this.customername = customername;
        this.seatnumber = seatnumber;
        this.ticketprice = ticketprice;


    }
}
