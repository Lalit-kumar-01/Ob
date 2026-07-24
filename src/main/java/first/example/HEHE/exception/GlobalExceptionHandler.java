package first.example.HEHE.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<String> handleEmployeeNotFound(EmployeeNotFoundException ex) {

        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);

    }
     @ExceptionHandler(ValidationException.class)
    public ResponseEntity<List<String>> handleValidException(ValidationException ex){
        return new ResponseEntity<>(
                ex.getErrors(),
                HttpStatus.BAD_REQUEST
        );
     }

     @ExceptionHandler(PatchException.class)
    public ResponseEntity<List<String>> HandlePatchException (PatchException ex){
        return new ResponseEntity<>(ex.getErr(),
         HttpStatus.BAD_REQUEST
        );
     }

     @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<String>> handleMethodArgumentNotValid(MethodArgumentNotValidException ex){
        List <String>  errors =new ArrayList<>();
         ex.getBindingResult().getFieldErrors().forEach(error ->
                 errors.add(error.getDefaultMessage()));

         return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
     }
     @ExceptionHandler(UserAlreadyExistsException.class)
     public  ResponseEntity<String> handleUserAlreadyExists(UserAlreadyExistsException ex){
         return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
     }


     @ExceptionHandler(UserNotFoundException.class)
     public ResponseEntity<String> handleUserNotFound(UserNotFoundException ex){
        return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
     }

     @ExceptionHandler(InvalidCredentialException.class)
     public ResponseEntity<String> handleInvalidCredentialException(InvalidCredentialException ex){
        return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
     }


}