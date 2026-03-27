package edu.mu25.Frisorapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Kund {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;




    private String namn;
    private String mail;
    public long getId() {
        return id;
    }

    public String getNamn() {
        return namn;
    }

    public String getMail() {
        return mail;
    }
    public void setId(long id) {
        this.id = id;
    }

    public void setNamn(String namn) {
        this.namn = namn;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }
}
