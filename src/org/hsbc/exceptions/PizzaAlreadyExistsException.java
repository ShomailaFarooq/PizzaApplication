package org.hsbc.exceptions;

//Exception that is raised when a pizza with a unique name already exists
public class PizzaAlreadyExistsException extends RuntimeException {

	public PizzaAlreadyExistsException()
	{
		super("Pizza already exists!");
	}
}
