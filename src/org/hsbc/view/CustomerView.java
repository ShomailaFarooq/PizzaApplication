package org.hsbc.view;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.stream.Stream;

import org.hsbc.beans.Pizza;
import org.hsbc.exceptions.NoPizzaFoundException;
import org.hsbc.exceptions.PizzaAlreadyExistsException;
import org.hsbc.storage.PizzaStore;
import org.hsbc.storage.PizzaStoreFactory;

public class CustomerView {

	private PizzaStore pizzaStore;
	
	//Pizza store object retrieved from Factory class
	public CustomerView(int code)
	{
		pizzaStore = PizzaStoreFactory.getPizzaStore(code);
	}
	
	//Function to take input of details from user and add pizza to the store
	public void addPizzaDetailsAndStore() {
		Scanner sc = new Scanner(System.in);
		while(true)
		{
			try {
				System.out.print("Enter name of pizza => ");
				String pizzaName = sc.nextLine();
				System.out.print("Enter size of pizza (in cms) => ");
				int size = sc.nextInt();
				System.out.println("Enter major ingredient 1 => ");
				sc.nextLine();
				String majorIngredient1 = sc.nextLine();
				System.out.println("Enter major ingredient 2 => ");
				//sc.nextLine();
				String majorIngredient2 = sc.nextLine();
				System.out.println("Enter major ingredient 3 => ");
				//sc.nextLine();
				String majorIngredient3 = sc.nextLine();
				System.out.println("Enter weight of pizza => ");
				float weight = sc.nextFloat();
				System.out.println("Enter price of pizza => ");
				float price = sc.nextFloat();
				pizzaStore.addNewPizza(new Pizza(pizzaName,size,majorIngredient1,majorIngredient2,majorIngredient3,weight,price));
				break;
			}
			catch(InputMismatchException exp){
				System.out.println("Incorrect entry! Please start again!");
				sc.next();
			}
			catch(PizzaAlreadyExistsException exp){
				System.out.println(exp.getMessage());
				break;
			}
			catch(Exception exp){
				System.out.println(exp.getMessage());
				break;
			}
		}
	}

	//Function displays names of pizza that match the input name
	public void displayPizzaDetailsByName() {
		Scanner sc = new Scanner(System.in);
		String name = null;
		while(true)
		{
			try
			{
				System.out.print("Enter pizza name => ");
				name = sc.nextLine();
				Pizza pizza = pizzaStore.getPizzaByName(name);
				System.out.println(pizza);
				break;
			}
			catch(InputMismatchException exp){
				System.out.println("Incorrect entry! Please enter valid name!");
			}
			catch(NoPizzaFoundException exp){
				System.out.println(exp.getMessage());
				break;
			}
			catch(Exception exp) {
				System.out.println(exp.getMessage());
				break;
			}
		}
	}
	
	//Function prints pizza details if size matches
	public void printPizzaNamesBySize() {
		Scanner sc = new Scanner(System.in);
		int size = 0;
		while(true)
		{
			try
			{
				System.out.print("\nEnter pizza size => ");
				size = sc.nextInt();
				Pizza[] pizzas = pizzaStore.getPizzaNamesBySize(size);
				Stream.of(pizzas).forEach(pizza -> {System.out.println(pizza);});
				break;
			}
			catch(InputMismatchException exp){
				System.out.print("Incorrect entry! Please enter valid name!");
				sc.next();
			}
			catch(NoPizzaFoundException exp){
				System.out.println(exp.getMessage());
				break;
			}
			catch(Exception exp) {
				System.out.println(exp.getMessage());
				break;
			}
		}
	}
}
