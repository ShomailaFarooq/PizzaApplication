package org.hsbc.storage;

//Factory class to return pizza store object to view layer
public class PizzaStoreFactory {

	public static PizzaStore getPizzaStore(int code){
		switch(code)
		{
			//Case to return pizza store that stores pizzas as an array
			case 1:
				return new PizzaStoreImpl();
			
			//Case to return pizza store that stores pizzas as an ArrayList
			case 2:
				return new PizzaListStoreImpl();
				
			//Case to return pizza store that stores pizzas as a TreeSet
			case 3:
				return new PizzaSortedStoreImpl();
				
			//Case to return pizza store that stores pizzas as a HashMap		
			default:
				return new PizzaMapStoreImpl();
		}
	}
}
