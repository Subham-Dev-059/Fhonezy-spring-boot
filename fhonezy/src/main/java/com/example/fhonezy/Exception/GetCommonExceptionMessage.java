package com.example.fhonezy.Exception;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class GetCommonExceptionMessage {

    public String sendMessage(String path){
        String message = "You Are Not Authorize To Perform This Operation ";
        if (path.startsWith("/api/store")) {
            message = "You are not allowed to access this store.....!!";
        } else if (path.startsWith("/api/category")) {
            message = "You Cannot access this store.....!!";
        } else if (path.startsWith("/api/user")) {
            message = "User access denied";
        } else {
            message = "You Are Not Authorize To Perform This Operation.....!!";
        }
        return message;
    }
}
