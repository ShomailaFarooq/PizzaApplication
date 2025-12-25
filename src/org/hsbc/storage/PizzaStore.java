package org.hsbc.storage;

import org.hsbc.beans.Pizza;
import org.hsbc.exceptions.NoPizzaFoundException;
import org.hsbc.exceptions.PizzaAlreadyExistsException;

//Interface to specify methods that need to implemented by the pizza store
public interface PizzaStore {
	void addNewPizza(Pizza e) throws PizzaAlreadyExistsException;
	Pizza getPizzaByName(String pizzaName) throws NoPizzaFoundException;
	Pizza[] getPizzaNamesBySize(int size) throws NoPizzaFoundException;
}
