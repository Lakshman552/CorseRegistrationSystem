package com.mvc.model;

import java.time.LocalDate;
import jakarta.persistence.*;

@Entity
@Table(name="registrations", uniqueConstraints=@UniqueConstraint(columnNames={"student_id","course_id"}))
public class Registration {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    @ManyToOne(optional=false) @JoinColumn(name="student_id")
    private Student student;
    @ManyToOne(optional=false) @JoinColumn(name="course_id")
    private Course course;
    private LocalDate registrationDate=LocalDate.now();
    private String status="REGISTERED";

    public int getId(){return id;} public void setId(int id){this.id=id;}
    public Student getStudent(){return student;} public void setStudent(Student student){this.student=student;}
    public Course getCourse(){return course;} public void setCourse(Course course){this.course=course;}
    public LocalDate getRegistrationDate(){return registrationDate;} public void setRegistrationDate(LocalDate registrationDate){this.registrationDate=registrationDate;}
    public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
}
