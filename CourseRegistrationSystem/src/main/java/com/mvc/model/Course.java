package com.mvc.model;

import java.math.BigDecimal;
import jakarta.persistence.*;

@Entity
@Table(name="courses")
public class Course {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    @Column(unique=true, nullable=false)
    private String courseCode;
    @Column(nullable=false)
    private String courseName;
    @Column(length=1500)
    private String description;
    private String duration;
    @Column(precision=10, scale=2)
    private BigDecimal fees;
    private int totalSeats;
    private int availableSeats;
    private boolean active=true;

    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getCourseCode(){return courseCode;} public void setCourseCode(String courseCode){this.courseCode=courseCode;}
    public String getCourseName(){return courseName;} public void setCourseName(String courseName){this.courseName=courseName;}
    public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
    public String getDuration(){return duration;} public void setDuration(String duration){this.duration=duration;}
    public BigDecimal getFees(){return fees;} public void setFees(BigDecimal fees){this.fees=fees;}
    public int getTotalSeats(){return totalSeats;} public void setTotalSeats(int totalSeats){this.totalSeats=totalSeats;}
    public int getAvailableSeats(){return availableSeats;} public void setAvailableSeats(int availableSeats){this.availableSeats=availableSeats;}
    public boolean isActive(){return active;} public void setActive(boolean active){this.active=active;}
}
