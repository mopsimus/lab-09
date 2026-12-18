package by.edu.lab;
import java.util.*;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
@RestControllerAdvice public class ApiExceptionHandler {
 public record ApiError(int status,String code,String message,Map<String,String> fieldErrors){}
 @ExceptionHandler(NotFoundException.class) ResponseEntity<ApiError> notFound(NotFoundException e){return make(404,"NOT_FOUND",e.getMessage(),Map.of());}
 @ExceptionHandler(ConflictException.class) ResponseEntity<ApiError> conflict(ConflictException e){return make(409,"CONFLICT",e.getMessage(),Map.of());}
 @ExceptionHandler(MethodArgumentNotValidException.class) ResponseEntity<ApiError> invalid(MethodArgumentNotValidException e){Map<String,String> fields=new LinkedHashMap<>();e.getBindingResult().getFieldErrors().forEach(f->fields.putIfAbsent(f.getField(),f.getDefaultMessage()));return make(400,"VALIDATION_ERROR","Некорректные данные",fields);}
 @ExceptionHandler({HttpMessageNotReadableException.class,MethodArgumentTypeMismatchException.class}) ResponseEntity<ApiError> bad(Exception e){return make(400,"BAD_REQUEST","Некорректный запрос",Map.of());}
 private ResponseEntity<ApiError> make(int status,String code,String msg,Map<String,String> fields){return ResponseEntity.status(status).body(new ApiError(status,code,msg,fields));}
}