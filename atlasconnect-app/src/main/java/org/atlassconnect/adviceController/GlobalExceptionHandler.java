package org.atlassconnect.adviceController;

import org.atlassconnect.common.DatesConflictsException;
import org.atlassconnect.common.InvalidValueException;
import org.atlassconnect.common.ResourceAlreadyExistException;
import org.atlassconnect.common.ResourceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.atlassconnect.dto.ApiResponseErrorDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private ResponseEntity<ApiResponseErrorDto> buildResponse(
            HttpServletRequest request ,
            HttpStatus status ,
            String message
    ){
        ApiResponseErrorDto apiErrorResponseDto = new ApiResponseErrorDto(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                message,
                request.getRequestURI()
        );
        return  ResponseEntity.status(status).body(apiErrorResponseDto);
    }

    /// handle resource not found exception
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponseErrorDto> handleResourceNotFound(
            ResourceNotFoundException exception,
            HttpServletRequest request
    ){
        return  buildResponse(request , HttpStatus.NOT_FOUND , exception.getMessage()) ;
    }

    /// handle invalid value exception
    @ExceptionHandler(InvalidValueException.class)
    public ResponseEntity<ApiResponseErrorDto> handleInvalidValue(
            InvalidValueException exception,
            HttpServletRequest request
    ){
        return buildResponse(request , HttpStatus.BAD_REQUEST , exception.getMessage());
    }

    /// handle dates conflicts exception
    @ExceptionHandler(DatesConflictsException.class)
    public ResponseEntity<ApiResponseErrorDto> handleDatesConflict(
            DatesConflictsException exception,
            HttpServletRequest request
    ){
        return buildResponse(request , HttpStatus.CONFLICT , exception.getMessage());
    }

    /// handle the resource already exist exception
    @ExceptionHandler(ResourceAlreadyExistException.class)
    public ResponseEntity<ApiResponseErrorDto> handleResourceAlreadyExist(
            ResourceAlreadyExistException exception,
            HttpServletRequest request
    ){
        return buildResponse(request , HttpStatus.CONFLICT , exception.getMessage());
    }
}
