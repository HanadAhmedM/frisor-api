package edu.mu25.Frisorapi.Dto;

public class BookingDto {
    private long id;
    private String datum;
    private String tid;
    private long barberareId;
    private long kundId;

    public String getTid() {
        return tid;
    }

    public void setTid(String tid) {
        this.tid = tid;
    }

    public long getId() {
        return id;
    }

    public String getDatum() {
        return datum;
    }

    public long getBarberareId() {
        return barberareId;
    }

    public long getKundId() {
        return kundId;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setDatum(String datum) {
        this.datum = datum;
    }

    public void setBarberareId(long barberareId) {
        this.barberareId = barberareId;
    }

    public void setKundId(long kundId) {
        this.kundId = kundId;
    }
}
