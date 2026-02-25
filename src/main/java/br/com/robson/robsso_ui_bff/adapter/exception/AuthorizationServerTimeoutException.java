package br.com.robson.robsso_ui_bff.adapter.exception;

public class AuthorizationServerTimeoutException extends RuntimeException {

    public AuthorizationServerTimeoutException(String operation, Throwable cause) {
        super("Authorization Server timeout during operation: " + operation, cause);
    }
}