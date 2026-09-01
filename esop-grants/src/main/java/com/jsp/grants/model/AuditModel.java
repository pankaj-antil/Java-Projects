package com.jsp.grants.model;

import lombok.Data;

import java.util.Date;

@Data
public class AuditModel {

    private Date createdDate;
    private Date modifiedDate;
    private String createdBy;
    private String modifiedBy;
}
