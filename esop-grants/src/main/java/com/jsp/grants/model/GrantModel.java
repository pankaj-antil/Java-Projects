package com.jsp.grants.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigInteger;
import java.util.Date;

@Data
@Entity
@Table(name = "ease_grants")
public class GrantModel extends AuditModel{

    @Id
    @Column(name="alt_key")
    private BigInteger altKey;

    @Column(name="emp_id")
    private String empId;

    @Column(name="emp_band")
    private String empBand;

    @Column(name="grant_numbers")
    private Long grantNumbers;

    @Column(name="grant_price")
    private Double grantPrice;

    @Column(name="grant_status")
    private String grantStatus;

    @Column(name="is_accepted")
    private String isAccepted;

    @Column(name="frequency")
    private Long frequency;

    @Column(name="accepted_date")
    private Date acceptedDate;


}
