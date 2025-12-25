package org.hsbc.exceptions;

//Exception that is raised when a pizza is not found in the store
public class NoPizzaFoundException extends RuntimeException {

	public NoPizzaFoundException()
	{
		super("No Pizza Found!");
	}
}