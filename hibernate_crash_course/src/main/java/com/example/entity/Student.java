package com.example.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "student")
public class Student {

    @Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    private long studnetid;

    @Column(name = "student_name", length = 100,unique = true)
    private  String name;

    @Column(name = "college_name", length = 200,nullable = true)
    private String college;

    private String phone;

    private  String fathername;

    private boolean active = true;

    @OneToMany(mappedBy = "student", fetch = FetchType.LAZY, cascade = CascadeType.ALL,orphanRemoval = true)
    private List<Certificate> certificates = new ArrayList<>();

    @Lob
    private String about;

    public long getStudnetid() {
        return studnetid;
    }

    public void setStudnetid(long studnetid) {
        this.studnetid = studnetid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCollege(String college) {
        this.college = college;
    }

    public String getCollege() {
        return college;
    }

    public void setFathername(String fathername) {
        this.fathername = fathername;
    }

    public String getFathername() {
        return fathername;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getActive() {
        return phone;
    }

    public void setAbout(String about) {
        this.about = about;
    }

    public String getAbout() {
        return about;
    }

    public void setCertificates(List<Certificate> certificates) {
        this.certificates = certificates;
    }

    public List<Certificate> getCertificates() {
        return certificates;
    }
}

