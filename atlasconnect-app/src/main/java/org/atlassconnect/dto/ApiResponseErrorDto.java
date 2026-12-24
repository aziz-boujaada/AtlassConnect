package org.atlassconnect.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@AllArgsConstructor
public class ApiResponseErrorDto {
    private LocalDateTime timestamp;
    private int status;
    private String error ;
    private String message;
    private String path ;
}
