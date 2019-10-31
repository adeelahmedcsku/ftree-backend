package com.nisum.familyTree.exception;

import org.springframework.security.core.AuthenticationException;

/**
 * Created by bnv on 5/08/2017.
 */
public class UserValidationException extends AuthenticationException {

    public UserValidationException(String message) {
        super(message);
    }
}
