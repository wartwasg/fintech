package com.fintech.fintech.models;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomResponseBody {
    private String subject;
    private String message;
    private String status;
}
