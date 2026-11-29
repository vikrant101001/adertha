package com.adertha.bora.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.ErrorResponseException;

/** Bora names are unique (case-insensitive). Returned to the client as 409 Conflict. */
public class BoraNameTakenException extends ErrorResponseException {

	public BoraNameTakenException(String name) {
		super(HttpStatus.CONFLICT,
				ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, "A Bora named '" + name + "' already exists"),
				null);
	}

}
