package com.project.log.domain.exception;

import java.io.Serial;

public class NotFoundException extends NegocioException {

    @Serial
    private static final long serialVersionUID = 1L;

    public NotFoundException(String message) {
        super(message);
    }
}
