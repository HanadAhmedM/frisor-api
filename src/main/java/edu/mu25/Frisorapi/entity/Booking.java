package edu.mu25.Frisorapi.entity;

import jakarta.persistence.*;

@Entity
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String datum;
    private String tid;
   @ManyToOne
    private Kund kund;

   @ManyToOne
    private Barberare barberare;

    public long getId() {
        return id;
    }

    public String getDatum() {
        return datum;
    }

    public String getTid() {
        return tid;
    }

    public Kund getKund() {
        return kund;
    }

    public Barberare getBarberare() {
        return barberare;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setDatum(String datum) {
        this.datum = datum;
    }

    public void setTid(String tid) {
        this.tid = tid;
    }

    public void setKund(Kund kund) {
        this.kund = kund;
    }

    public void setBarberare(Barberare barberare) {
        this.barberare = barberare;
    }
}
