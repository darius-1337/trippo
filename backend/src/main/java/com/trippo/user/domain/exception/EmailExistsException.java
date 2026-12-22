package com.trippo.user.domain.exception;

import com.trippo.shared.domain.exception.DomainException;

public class EmailExistsException extends DomainException {

    public EmailExistsException() {
        super("Este email ya esta en uso");
    }
}
