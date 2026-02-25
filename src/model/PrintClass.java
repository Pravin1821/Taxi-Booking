package model;

public class PrintClass {
    private int taxiId;
    private int custId;
    private String from;
    private String to;
    private int picupTime;
    private int dropTime;
    private double charge;

    public PrintClass(int taxiId, int custId, String from, String to, int picupTime) {
        this.taxiId = taxiId;
        this.custId = custId;
        this.from = from;
        this.to = to;
        this.picupTime = picupTime;
        this.dropTime = calculateDropTime();
        this.charge = calculateCharge();
    }

    public int calculateDropTime()
    {
        return picupTime + ((int)to.charAt(0) - (int)from.charAt(0));
    }
    public int calculateCharge(){
        int distance = Math.abs(to.charAt(0) - from.charAt(0)
        );

        int charge = 100 + (((distance * 15) - 3) * 10);
        return charge;
    }

    public int getTaxiId() {
        return taxiId;
    }

    public void setTaxiId(int taxiId) {
        this.taxiId = taxiId;
    }

    public int getCustId() {
        return custId;
    }

    public void setCustId(int custId) {
        this.custId = custId;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public int getPicupTime() {
        return picupTime;
    }

    public void setPicupTime(int picupTime) {
        this.picupTime = picupTime;
    }

    public int getDropTime() {
        return dropTime;
    }

    public double getCharge() {
        return charge;
    }

    @Override
    public String toString() {
        return "{" +
                "taxiId=" + taxiId +
                ", custId=" + custId +
                ", from='" + from + '\'' +
                ", to='" + to + '\'' +
                ", picupTime=" + picupTime +
                ", dropTime=" + dropTime +
                ", charge=" + charge +
                '}';
    }
}
