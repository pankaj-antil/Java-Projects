package com.jsp.grants.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AppResponseDto {
    private String status;
    private String statusCode;
    private Object date;
    private String errorMessage;
}
