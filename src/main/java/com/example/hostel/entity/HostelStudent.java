package com.example.hostel.entity;
import jakarta.persistence.*;
import java.time.LocalDate;
@Entity
@Table(name="hostel_students")
public class HostelStudent {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long studentId;
 @Column(nullable=false) private String studentName;
 @Column(nullable=false) private String roomNumber;
 @Column(nullable=false) private LocalDate admissionDate;
 @Column(nullable=false) private double totalFees;
 @Column(nullable=false) private double feesPaid;
 @Column(nullable=false) private double pendingFees;
 public HostelStudent() {}
 public Long getStudentId(){return studentId;} public void setStudentId(Long v){studentId=v;}
 public String getStudentName(){return studentName;} public void setStudentName(String v){studentName=v;}
 public String getRoomNumber(){return roomNumber;} public void setRoomNumber(String v){roomNumber=v;}
 public LocalDate getAdmissionDate(){return admissionDate;} public void setAdmissionDate(LocalDate v){admissionDate=v;}
 public double getTotalFees(){return totalFees;} public void setTotalFees(double v){totalFees=v;}
 public double getFeesPaid(){return feesPaid;} public void setFeesPaid(double v){feesPaid=v;}
 public double getPendingFees(){return pendingFees;} public void setPendingFees(double v){pendingFees=v;}
}
