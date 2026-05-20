package com.fukuryo.kikan.model.master;

import java.sql.Date;
import java.sql.Time;

public class Employee {
    private String empId;
    private String empName;
    private String gender;
    private Integer age;
    private String department;
    private String position;
    private String phone;
    private String email;
    private String address;
    private Date hireDate;
    private String status;
    private Date torokuymd;
    private Time torokuhms;
    private Date koshinymd;
    private Time koshinhms;

    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }
    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public Date getHireDate() { return hireDate; }
    public void setHireDate(Date hireDate) { this.hireDate = hireDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Date getTorokuymd() { return torokuymd; }
    public void setTorokuymd(Date torokuymd) { this.torokuymd = torokuymd; }
    public Time getTorokuhms() { return torokuhms; }
    public void setTorokuhms(Time torokuhms) { this.torokuhms = torokuhms; }
    public Date getKoshinymd() { return koshinymd; }
    public void setKoshinymd(Date koshinymd) { this.koshinymd = koshinymd; }
    public Time getKoshinhms() { return koshinhms; }
    public void setKoshinhms(Time koshinhms) { this.koshinhms = koshinhms; }
}
