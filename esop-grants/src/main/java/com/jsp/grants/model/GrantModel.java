package com.jsp.grants.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigInteger;
import java.util.Date;

@Data   // automatic getters,setters, toString using lombok annotation
@Entity
@Table(name = "ease_grants")
public class GrantModel extends AuditModel{

    @Id
    @Column(name="alt_key")
    private BigInteger altKey;  //sg

    @Column(name="emp_id")
    private String empId;   //dto

    @Column(name="emp_band")
    private String empBand;  //dto

    @Column(name="grant_numbers")
    private Long grantNumbers;  //dto

    @Column(name="grant_price")
    private Double grantPrice;   //dto

    @Column(name="grant_status")
    private String grantStatus;  //pending

    @Column(name="is_accepted")
    private String isAccepted;   //pending

    @Column(name="frequency")
    private Long frequency;     //dto

    @Column(name="accepted_date")
    private Date acceptedDate;   //null -> table allow null


}
