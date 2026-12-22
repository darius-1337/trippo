package com.trippo.user.domain.exception;

import com.trippo.shared.domain.exception.DomainException;

public class InvalidCredentialsException extends DomainException {

    public InvalidCredentialsException() {
        super("Las credenciales no son correctas");
    }
}
