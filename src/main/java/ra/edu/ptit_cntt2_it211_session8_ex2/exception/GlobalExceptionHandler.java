package ra.edu.ptit_cntt2_it211_session8_ex2.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ra.edu.ptit_cntt2_it211_session8_ex2.model.dto.response.ApiDataResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiDataResponse<?>> handleValidation(
            MethodArgumentNotValidException e
    ) {
        String message = "Dữ liệu không hợp lệ";
        if (e.getBindingResult().getFieldError() != null) {
            message = e.getBindingResult().getFieldError().getDefaultMessage();
        }

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        false,
                        message,
                        null,
                        HttpStatus.BAD_REQUEST
                ),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiDataResponse<?>> handleException(Exception e) {

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        false,
                        e.getMessage(),
                        null,
                        HttpStatus.BAD_REQUEST
                ),
                HttpStatus.BAD_REQUEST
        );
    }
}
