package com.example.fhonezy.Exception;

import java.nio.file.AccessDeniedException;

public class StoreAccessDeniedError extends AccessDeniedException {

    public StoreAccessDeniedError(String file) {
        super(file);
    }
}
