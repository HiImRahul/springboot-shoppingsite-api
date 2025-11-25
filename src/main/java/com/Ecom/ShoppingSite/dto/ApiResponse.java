package com.Ecom.ShoppingSite.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse {
    private boolean hasError;
    private int errorCode;
    private String message;
    private String debugMessage;
    private Object response;
}
