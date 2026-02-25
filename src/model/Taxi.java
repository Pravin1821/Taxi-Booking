package model;

public class Taxi {
    private int taxiId;
    private String currLoc;
    private double earning;
    private boolean isAvailable;
    public Taxi(int id) {
        this.taxiId = id;
        this.currLoc = "A";
        this.earning = 0;
        this.isAvailable = true;
    }
    public int getTaxiId() {
        return taxiId;
    }

    public void setTaxiId(int taxiId) {
        this.taxiId = taxiId;
    }

    public String getCurrLoc() {
        return currLoc;
    }

    public void setCurrLoc(String currLoc) {
        this.currLoc = currLoc;
    }

    public double getEarning() {
        return earning;
    }

    public void setEarning(double earning) {
        this.earning = earning;
    }

    public boolean getisAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }
}
