package com.example.hostel.dto;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
public class HostelStudentRequest {
 @NotBlank private String studentName;
 @NotBlank @Pattern(regexp="[A-Za-z0-9/-]{1,10}", message="Room number may contain letters, numbers, / or - (max 10 characters)") private String roomNumber;
 @NotNull private LocalDate admissionDate;
 @NotNull @DecimalMin("0.0") private Double totalFees;
 @NotNull @DecimalMin("0.0") private Double feesPaid;
 public String getStudentName(){return studentName;} public void setStudentName(String v){studentName=v;}
 public String getRoomNumber(){return roomNumber;} public void setRoomNumber(String v){roomNumber=v;}
 public LocalDate getAdmissionDate(){return admissionDate;} public void setAdmissionDate(LocalDate v){admissionDate=v;}
 public Double getTotalFees(){return totalFees;} public void setTotalFees(Double v){totalFees=v;}
 public Double getFeesPaid(){return feesPaid;} public void setFeesPaid(Double v){feesPaid=v;}
}
