package com.mvc.model;

import jakarta.persistence.*;

@Entity
@Table(name="students")
public class Student {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    private int id;
    private String name;
    @Column(unique=true, nullable=false)
    private String email;
    @Column(nullable=false)
    private String password;
    private String mobile;
    private String department;
    private String gender;
    @Column(length=1000)
    private String address;
    private String dateOfBirth;

    public int getId(){return id;} public void setId(int id){this.id=id;}
    public String getName(){return name;} public void setName(String name){this.name=name;}
    public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
    public String getPassword(){return password;} public void setPassword(String password){this.password=password;}
    public String getMobile(){return mobile;} public void setMobile(String mobile){this.mobile=mobile;}
    public String getDepartment(){return department;} public void setDepartment(String department){this.department=department;}
    public String getGender(){return gender;} public void setGender(String gender){this.gender=gender;}
    public String getAddress(){return address;} public void setAddress(String address){this.address=address;}
    public String getDateOfBirth(){return dateOfBirth;} public void setDateOfBirth(String dateOfBirth){this.dateOfBirth=dateOfBirth;}
}
