package com.myapp.exceptions;

@SuppressWarnings("serial")
public class DatabaseConnectivityException extends Exception {

	public DatabaseConnectivityException(String message) {
		super(message);
	}
}
