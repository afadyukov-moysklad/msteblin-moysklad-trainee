package io.github.msteblin.Marketplace;

import io.github.msteblin.Marketplace.exception.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.PrintWriter;
import java.io.StringWriter;

@RestControllerAdvice
@SuppressWarnings("unused")
@Slf4j
public class ExceptionHandler {
    @org.springframework.web.bind.annotation.ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleNotFoundException(NotFoundException exception) {
        printStackTrace(exception);
        return new ErrorResponse("Not found", exception.getMessage());
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(BadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleBadRequestException(BadRequestException exception) {
        printStackTrace(exception);
        return new ErrorResponse("Bad request", exception.getMessage());
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(IdempotencyException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleIdempotencyException(IdempotencyException exception) {
        printStackTrace(exception);
        return new ErrorResponse("Idempotency error", exception.getMessage());
    }

    private void printStackTrace(Exception e) {
        StringWriter s = new StringWriter();
        e.printStackTrace(new PrintWriter(s));
        log.trace("Stack trace: {}", s);
    }
}
