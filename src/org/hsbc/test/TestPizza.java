package org.hsbc.test;

import java.util.InputMismatchException;
import java.util.Scanner;

import org.hsbc.view.CustomerView;

public class TestPizza {
	
	//Driver function to check if all methods of view are working correctly
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		//While loop runs till appropriate storage type is chosen
		CustomerView view = null;
		while(true)
		{
			try 
			{
				System.out.println("Choose storage type::");
				System.out.println("1. Array\n2. ArrayList\n3.TreeSet\n(Press any other number for map storage)");
				System.out.println("Enter your choice => ");
				int code = scanner.nextInt();
				view = new CustomerView(code);
				break;
			}
			catch(InputMismatchException exp){
				System.out.println("Incorrect Entry! Enter again!");
				scanner.next();
			}
			catch(Exception exp) {
				System.out.println(exp.getMessage());
				scanner.next();
			}	
		}
		int choice = 0;
		do {
			System.out.println("\n***PIZZA STORE***");
			System.out.println("1.Add Pizza\n2.Print pizza details by name\n3.Print pizza names by size\n4.Exit");
			System.out.print("Enter your choice => ");
			choice = scanner.nextInt();
			switch(choice)
			{
				//Case for adding a pizza in the store
				case 1:
					view.addPizzaDetailsAndStore();
					break;
				
				//Case to display pizza details by name
				case 2:
					view.displayPizzaDetailsByName();
					break;
				
				//Case to display pizza names by size
				case 3:
					view.printPizzaNamesBySize();
					break;
				
				//Case to exit store
				case 4:
					System.out.println("Thank you for visiting!");
					scanner.close();
					break;
				
				//Case when no option matches
				default:
					System.out.println("Invalid choice! Please enter valid choice!");
					break;
			}
		}while(choice!=4);
	}
}
