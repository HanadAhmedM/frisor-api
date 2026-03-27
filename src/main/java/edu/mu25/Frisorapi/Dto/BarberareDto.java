package edu.mu25.Frisorapi.Dto;

public class BarberareDto {
    private long id;
    private String namn;
    private String phoneNumber;
    public long getId() {
        return id;
    }

    public String getNamn() {
        return namn;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setNamn(String namn) {
        this.namn = namn;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
