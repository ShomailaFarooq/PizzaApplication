package org.hsbc.storage;

import java.util.Arrays;

import org.hsbc.beans.Pizza;
import org.hsbc.exceptions.NoPizzaFoundException;
import org.hsbc.exceptions.PizzaAlreadyExistsException;

public class PizzaStoreImpl implements PizzaStore{

	private Pizza[] pizzaList;
	private static int noOfPizzas;
	
	//default constructor: data added for testing
	public PizzaStoreImpl()
	{
		pizzaList = new Pizza[10];
		pizzaList[0] = new Pizza("Veg Margherita",15,"Cheese","Tomato","Butter",50,200);
		pizzaList[1] = new Pizza("Chicken Supreme",20,"Chicken","Tomato","Jalapeno",80,450);
		pizzaList[2] = new Pizza("Veg Maharaja",20,"Tomato","Paneer","Capsicum",80,380);
	}
	
	static {
		noOfPizzas = 3;
	}
	
	//function to attempt to add new pizza to the store
	@Override
	public void addNewPizza(Pizza pizza) throws PizzaAlreadyExistsException {
		try
		{
			this.getPizzaByName(pizza.getPizzaName());
		}
		catch(NoPizzaFoundException exp)
		{
			pizzaList[noOfPizzas] = pizza;
			noOfPizzas++;
			return;
		}
		throw new PizzaAlreadyExistsException();
	}

	//Function to return pizza that matches the given name
	@Override
	public Pizza getPizzaByName(String pizzaName) throws NoPizzaFoundException {
		for(int i=0;i<noOfPizzas;i++)
		{
			if(pizzaList[i].getPizzaName().equalsIgnoreCase(pizzaName))
				return pizzaList[i];
		}
		throw new NoPizzaFoundException();
	}

	//Function to return a list of pizza that matches the input size
	@Override
	public Pizza[] getPizzaNamesBySize(int size) throws NoPizzaFoundException {
		Pizza[] pizzaArray = new Pizza[noOfPizzas];
		int count = 0;
		for(int i=0;i<noOfPizzas;i++)
		{
			if(pizzaList[i].getSizeInCms() == size)
			{
				pizzaArray[count] = pizzaList[i];
				count++;
			}
		}
		if(count == 0)
			throw new NoPizzaFoundException();
		else
			return Arrays.copyOfRange(pizzaArray, 0, count);
	}

}
