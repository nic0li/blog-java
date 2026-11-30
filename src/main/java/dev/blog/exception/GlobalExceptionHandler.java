package dev.blog.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(
            Exception exception,
            HttpServletRequest request) {

        log.error(
                "An exception occurred: {}",
                exception.getMessage(),
                exception
        );

        HttpStatus status = switch (exception) {
            case BadRequestException ignored ->
                    HttpStatus.BAD_REQUEST;

            case UnauthorizedException ignored ->
                    HttpStatus.UNAUTHORIZED;

            case ForbiddenException ignored ->
                    HttpStatus.FORBIDDEN;

            case NotFoundException ignored ->
                    HttpStatus.NOT_FOUND;

            default ->
                    HttpStatus.INTERNAL_SERVER_ERROR;
        };

        ErrorResponse response = new ErrorResponse(
                LocalDateTime.now().format(FORMATTER),
                status.value(),
                status.getReasonPhrase(),
                exception.getMessage(),
                request.getRequestURI()
        );

        return ResponseEntity
                .status(status)
                .body(response);
    }
}