package com.adertha.user;

import org.springframework.stereotype.Component;

/** Who is using Adertha. Hardcoded until authentication exists; change only this class then. */
@Component
public class CurrentUser {

	public String username() {
		return "vikthoi";
	}

}
