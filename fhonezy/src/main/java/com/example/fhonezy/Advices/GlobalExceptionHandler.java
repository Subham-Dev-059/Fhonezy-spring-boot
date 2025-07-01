package com.example.fhonezy.Advices;

import com.example.fhonezy.Exception.*;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final GetCommonExceptionMessage commonExceptionMessage;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<ApiError>> handleExceptionErrors(MethodArgumentNotValidException exception){
        List<String> errors =  exception.getBindingResult().getAllErrors().stream().map(error->error.getDefaultMessage()).collect(Collectors.toList());
        ApiError apiError = ApiError.builder().status(HttpStatus.BAD_REQUEST).message("Input Validation Errors").subErrors(errors).build();
        return new ResponseEntity<>(new ApiResponse<>(apiError), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ApiResponse<?>> handleUserAlreadyExists(UserAlreadyExistsException ex) {
//        return ResponseEntity
//                .status(HttpStatus.CONFLICT)
//                .body(Map.of("error", ex.getMessage()));
        ApiError apiError = ApiError.builder().status(HttpStatus.CONFLICT).message(ex.getMessage()).build();
        return new ResponseEntity<>(new ApiResponse<>(apiError), HttpStatus.CONFLICT);
    }

    @ExceptionHandler(ResourceNotFound.class)
    public ResponseEntity<ApiResponse<?>> handleResourceNotFound(ResourceNotFound exception){
        ApiError apiError = ApiError.builder().status(HttpStatus.NOT_FOUND).message(exception.getMessage()).build();
        return buildErrorResponseEntity(apiError);
    }

    @ExceptionHandler(StoreAccessDeniedError.class)
    public ResponseEntity<ApiResponse<?>> handleStoreAccessDeniedException(StoreAccessDeniedError storeAccessDeniedError){
        ApiError apiError = ApiError.builder()
                .status(HttpStatus.UNAUTHORIZED)
                .message("You do not have access to this store")
                .build();
        return buildErrorResponseEntity(apiError);

    }

//    @ExceptionHandler(UserNotFound.class)
//    public ResponseEntity<ApiResponse<ApiError>> handleUsernameNotFoundException(UserNotFound exception){
//        ApiError apiError = ApiError.builder().status(HttpStatus.NOT_FOUND).message(exception.getMessage()).build();
//        return new ResponseEntity<>(new ApiResponse<>(apiError), HttpStatus.NOT_FOUND);
//    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<ApiError>> handleInternalServerError(Exception exception){
        ApiError apiError = ApiError.builder().status(HttpStatus.INTERNAL_SERVER_ERROR).message(exception.getMessage()).build();
        return new ResponseEntity<>(new ApiResponse<>(apiError), HttpStatus.INTERNAL_SERVER_ERROR);
    }

//    @ExceptionHandler(UsernameNotFoundException.class)
//    public ResponseEntity<ApiResponse<ApiError>> handleAuthenticationException(UsernameNotFoundException exception){
//        ApiError apiError = ApiError.builder().status(HttpStatus.NOT_FOUND).message(exception.getMessage()).build();
//        return new ResponseEntity<>(new ApiResponse<>(apiError), HttpStatus.NOT_FOUND);
//    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponse<?>> handleAuthenticationException(AuthenticationException exception){
        ApiError apiError = ApiError.builder().status(HttpStatus.UNAUTHORIZED).message(exception.getMessage()).build();
        return new ResponseEntity<>(new ApiResponse<>(apiError), HttpStatus.UNAUTHORIZED);
    }


    @ExceptionHandler(JwtException.class)
    public ResponseEntity<ApiResponse<ApiError>> handleJwtException(JwtException exception){
        ApiError apiError = ApiError.builder().status(HttpStatus.UNAUTHORIZED).message(exception.getMessage()).build();
        return new ResponseEntity<>(new ApiResponse<>(apiError), HttpStatus.UNAUTHORIZED);
    }



    @ExceptionHandler(JwtTokenMissingException.class)
    public ResponseEntity<ApiResponse<ApiError>> handleJwtTokenMissingException(JwtTokenMissingException exception){
        ApiError apiError = ApiError.builder().status(HttpStatus.UNAUTHORIZED).message(exception.getMessage()).build();
        return new ResponseEntity<>(new ApiResponse<>(apiError), HttpStatus.UNAUTHORIZED);
    }

//    @ExceptionHandler(UserNotFound.class)
//    public ResponseEntity<ApiResponse<ApiError>> handleUserNotFound(UserNotFound exception){
//        ApiError apiError = ApiError.builder().status(HttpStatus.NOT_FOUND).message(exception.getMessage()).build();
//        return new ResponseEntity<>(new ApiResponse<>(apiError), HttpStatus.NOT_FOUND);
//    }


    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<ApiError>> handleAccessDeniedException(AccessDeniedException accessDeniedException, HttpServletRequest request){

//        String fullPath = request.getRequestURI() +
//                (request.getQueryString() != null ? "?" + request.getQueryString() : "");
        String path = request.getRequestURI();
        String message = commonExceptionMessage.sendMessage(path);

        ApiError apiError = ApiError.builder().status(HttpStatus.UNAUTHORIZED).message(message).build();
        return new ResponseEntity<>(new ApiResponse<>(apiError), HttpStatus.FORBIDDEN);
    }
//
//    @ExceptionHandler(ExpiredJwtException.class)
//    public ResponseEntity<ApiResponse<?>> handleExpiredJwtToken(ExpiredJwtException exception){
//        ApiError apiError = ApiError.builder().status(HttpStatus.UNAUTHORIZED).message(exception.getLocalizedMessage()).build();
////        return new ResponseEntity<>(new ApiResponse<>(apiError), HttpStatus.UNAUTHORIZED);
//        return buildErrorResponseEntity(apiError);
//    }
//
//    @ExceptionHandler(MalformedJwtException.class)
//    public ResponseEntity<ApiResponse<?>> handleMalformedException(MalformedJwtException exception){
//        ApiError apiError = ApiError.builder().status(HttpStatus.UNAUTHORIZED).message(exception.getLocalizedMessage()).build();
//        return buildErrorResponseEntity(apiError);
//    }
//
//    @ExceptionHandler(SignatureException.class)
//    public ResponseEntity<ApiResponse<?>> handleMalformedException(SignatureException exception){
//        ApiError apiError = ApiError.builder().status(HttpStatus.UNAUTHORIZED).message(exception.getLocalizedMessage()).build();
//        return buildErrorResponseEntity(apiError);
//    }
//
//    @ExceptionHandler(UnsupportedJwtException.class)
//    public ResponseEntity<ApiResponse<?>> handleMalformedException(UnsupportedJwtException exception){
//        ApiError apiError = ApiError.builder().status(HttpStatus.UNAUTHORIZED).message(exception.getLocalizedMessage()).build();
//        return buildErrorResponseEntity(apiError);
//    }
//
//    @ExceptionHandler(IllegalArgumentException.class)
//    public ResponseEntity<ApiResponse<?>> handleMalformedException(IllegalArgumentException exception){
//        ApiError apiError = ApiError.builder().status(HttpStatus.UNAUTHORIZED).message(exception.getLocalizedMessage()).build();
//        return buildErrorResponseEntity(apiError);
//    }

    private ResponseEntity<ApiResponse<?>> buildErrorResponseEntity(ApiError apiError) {
        return new ResponseEntity<>(new ApiResponse<>(apiError),apiError.getStatus());
    }
}
