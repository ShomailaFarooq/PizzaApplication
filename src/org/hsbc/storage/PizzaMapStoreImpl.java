package org.hsbc.storage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.hsbc.beans.Pizza;
import org.hsbc.exceptions.NoPizzaFoundException;
import org.hsbc.exceptions.PizzaAlreadyExistsException;

//PizzaMapStoreImpl class that uses HashMap to store pizzas
public class PizzaMapStoreImpl implements PizzaStore{
	private Map<String,Pizza> pizzaDataMap;
	
	//Default constructor to create HashMap of pizzas
	public PizzaMapStoreImpl()
	{
		pizzaDataMap = new HashMap<String,Pizza>();
		Pizza pizza1 = new Pizza("Veg Margherita",15,"Cheese","Tomato","Butter",50,200);
		Pizza pizza2 = new Pizza("Chicken Supreme",20,"Chicken","Tomato","Jalapeno",80,450);
		Pizza pizza3 = new Pizza("Veg Maharaja",20,"Tomato","Paneer","Capsicum",80,380);
		pizzaDataMap.put(pizza1.getPizzaName(), pizza1);
		pizzaDataMap.put(pizza2.getPizzaName(), pizza2);
		pizzaDataMap.put(pizza3.getPizzaName(), pizza3);
	}

	//Function to add a new pizza in case it does not already exist
	public void addNewPizza(Pizza e) throws PizzaAlreadyExistsException {
		if(this.pizzaDataMap.containsKey(e.getPizzaName()))
			throw new PizzaAlreadyExistsException();
		this.pizzaDataMap.put(e.getPizzaName(),e);
	}

	//Function that returns a single pizza based on its name or throws exception indicating no pizza was found
	@Override
	public Pizza getPizzaByName(String pizzaName) throws NoPizzaFoundException {
		Pizza pizza = this.pizzaDataMap.get(pizzaName);
		if(pizza!=null)
			return pizza;
		throw new NoPizzaFoundException();
	}
	
	//Function that returns pizzas based on their size or throws exception indicating no pizza was found
	@Override
	public Pizza[] getPizzaNamesBySize(int size) throws NoPizzaFoundException {
		List<Pizza> pizzaList = new ArrayList<Pizza>();
		Set<String> keys = this.pizzaDataMap.keySet();
		for(String key:keys)
		{
			Pizza pizza = this.pizzaDataMap.get(key);
			if(pizza.getSizeInCms() == size)
				pizzaList.add(pizza);
		}
		if(pizzaList.size()==0)
			throw new NoPizzaFoundException();
		return pizzaList.toArray(new Pizza[pizzaList.size()]);
	}
}
