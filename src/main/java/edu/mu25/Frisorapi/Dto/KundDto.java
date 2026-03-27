package edu.mu25.Frisorapi.Dto;

public class KundDto {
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
        id = id;
    }

    public void setNamn(String namn) {
        this.namn = namn;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }
}
