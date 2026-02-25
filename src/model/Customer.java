package model;

public class Customer {
    private int id;
    private String pickLoc;
    private String dropLoc;
    private int pickTime;

    public Customer(int id, String pickLoc, String dropLoc, int pickTime) {
        this.id = id;
        this.pickLoc = pickLoc;
        this.dropLoc = dropLoc;
        this.pickTime = pickTime;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPickLoc() {
        return pickLoc;
    }

    public void setPickLoc(String pickLoc) {
        this.pickLoc = pickLoc;
    }

    public String getDropLoc() {
        return dropLoc;
    }

    public void setDropLoc(String dropLoc) {
        this.dropLoc = dropLoc;
    }

    public int getPickTime() {
        return pickTime;
    }

    public void setPickTime(int pickTime) {
        this.pickTime = pickTime;
    }
}
