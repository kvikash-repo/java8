package com.streams.example;

public class Student {
    private int sid;
    private String sname;
    private long phone;
    private String coursename;
    private double feepaid;
    private double feebal;

    public Student(int sid, String sname, long phone, String coursename, double feepaid, double feebal) {
        this.sid = sid;
        this.sname = sname;
        this.phone = phone;
        this.coursename = coursename;
        this.feepaid = feepaid;
        this.feebal = feebal;
    }

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public long getPhone() {
        return phone;
    }

    public void setPhone(long phone) {
        this.phone = phone;
    }

    public String getCoursename() {
        return coursename;
    }

    public void setCoursename(String coursename) {
        this.coursename = coursename;
    }

    public double getFeepaid() {
        return feepaid;
    }

    public void setFeepaid(double feepaid) {
        this.feepaid = feepaid;
    }

    public double getFeebal() {
        return feebal;
    }

    public void setFeebal(double feebal) {
        this.feebal = feebal;
    }

    @Override
    public String toString() {
        return "[" + sid +
                ", " + sname + '\'' +
                ", " + phone +
                ", " + coursename + '\'' +
                ", " + feepaid +
                ", " + feebal +
                ']';
    }
}