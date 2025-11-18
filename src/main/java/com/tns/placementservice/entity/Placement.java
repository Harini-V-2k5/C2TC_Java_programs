package com.tns.placementservice.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
@Table(name = "placements")
public class Placement {

    @Id
    private int id;  
    private String company;
    private String qualification;
    @Column(name = "placement_date") 
    private LocalDate date;
    private int year;

    // Default constructor
    public Placement() {
        super();
    }

    // Parameterized constructor
    public Placement(int id, String company, String qualification, LocalDate date, int year) {
        super();
        this.id = id;
        this.company = company;
        this.qualification = qualification;
        this.date = date;
        this.year = year;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    // toString method
    @Override
    public String toString() {
        return "Placement [id=" + id + ",  company=" + company + ", qualification=" + qualification + ", "
        		+ "date=" + date + ", year=" + year + "]";
    }
}
