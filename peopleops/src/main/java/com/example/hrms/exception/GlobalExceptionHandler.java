package com.example.hrms.exception;
import org.springframework.web.bind.annotation.*;import org.springframework.http.HttpStatus;import org.springframework.ui.Model;
import org.springframework.dao.DataIntegrityViolationException;import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.MethodArgumentNotValidException;
@ControllerAdvice public class GlobalExceptionHandler {
 @ExceptionHandler(IllegalArgumentException.class) @ResponseStatus(HttpStatus.BAD_REQUEST) String business(IllegalArgumentException e,Model m){m.addAttribute("message",e.getMessage());return "error";}
 @ExceptionHandler(MethodArgumentNotValidException.class) @ResponseStatus(HttpStatus.BAD_REQUEST) String validation(MethodArgumentNotValidException e,Model m){m.addAttribute("message",e.getBindingResult().getFieldErrors().stream().map(x->x.getField()+": "+x.getDefaultMessage()).distinct().collect(java.util.stream.Collectors.joining("; ")));return "error";}
 @ExceptionHandler({DataIntegrityViolationException.class,ObjectOptimisticLockingFailureException.class}) @ResponseStatus(HttpStatus.CONFLICT) String conflict(Exception e,Model m){m.addAttribute("message","A duplicate record or concurrent change was detected. Refresh and verify unique codes, email addresses and usernames.");return "error";}
 @ExceptionHandler(java.util.NoSuchElementException.class) @ResponseStatus(HttpStatus.NOT_FOUND) String missing(Exception e,Model m){m.addAttribute("message","Record not found");return "error";}
}