package org.hsbc.storage;

import org.hsbc.beans.Pizza;
import org.hsbc.exceptions.NoPizzaFoundException;
import org.hsbc.exceptions.PizzaAlreadyExistsException;

import java.util.ArrayList;
import java.util.List;

//PizzaListStoreImpl class that uses ArrayList to store pizzas
public class PizzaListStoreImpl implements PizzaStore {
	private List<Pizza> pizzaList;
	
	//Default constructor to create ArrayList of pizzas
	public PizzaListStoreImpl()
	{
		pizzaList = new ArrayList<Pizza>();
		pizzaList.add(new Pizza("Veg Margherita",15,"Cheese","Tomato","Butter",50,200));
		pizzaList.add(new Pizza("Chicken Supreme",20,"Chicken","Tomato","Jalapeno",80,450));
		pizzaList.add(new Pizza("Veg Maharaja",20,"Tomato","Paneer","Capsicum",80,380));
	}

	//Function to add a new pizza in case it does not already exist
	@Override
	public void addNewPizza(Pizza e) throws PizzaAlreadyExistsException {
		for(Pizza pizza:this.pizzaList)
		{
			if(pizza.compareTo(e)==0)
				throw new PizzaAlreadyExistsException();
		}
		this.pizzaList.add(e);
	}

	//Function that returns a single pizza based on its name or throws exception indicating no pizza was found
	@Override
	public Pizza getPizzaByName(String pizzaName) throws NoPizzaFoundException {
		int position = this.pizzaList.indexOf(new Pizza(pizzaName));
		if(position==-1)
			throw new NoPizzaFoundException();
		return this.pizzaList.get(position);
	}

	//Function that returns pizzas based on their size or throws exception indicating no pizza was found
	@Override
	public Pizza[] getPizzaNamesBySize(int size) throws NoPizzaFoundException {
		List<Pizza> pizzaArray = new ArrayList<Pizza>();
		for(Pizza pizza:this.pizzaList)
		{
			if(pizza.getSizeInCms() == size)
				pizzaArray.add(pizza);
		}
		if(pizzaArray.size()==0)
			throw new NoPizzaFoundException();
		else
			return pizzaArray.toArray(new Pizza[pizzaArray.size()]);
	}
}
