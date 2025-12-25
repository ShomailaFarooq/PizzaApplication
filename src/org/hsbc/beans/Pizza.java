package org.hsbc.beans;

import java.util.Date;

public class Pizza implements Comparable<Pizza> {
	private String pizzaName;
	private int sizeInCms; 
	private String majorIngredientOne; 
	private String majorIngredientTwo; 
	private String majorIngredientThree; 
	private float weight; 
	private float price;
	private Date insertionDate;
	
	//Default Constructor
	public Pizza()
	{
		pizzaName = new String();
		sizeInCms = 0;
		majorIngredientOne = new String();
		majorIngredientTwo = new String();
		majorIngredientThree = new String();
		weight = 0.0f;
		price = 0.0f;
		insertionDate = new Date(0);
	}
	
	//Constructor to create a pizza only with a name
	public Pizza(String pizzaName)
	{
		this();
		this.pizzaName = pizzaName;
	}
	
	//Constructor to specify pizza with all fields
	public Pizza(String pizzaName, int sizeInCms, String majorIngredientOne, String majorIngredientTwo,
			String majorIngredientThree, float weight, float price) {
		super();
		this.pizzaName = pizzaName;
		this.sizeInCms = sizeInCms;
		this.majorIngredientOne = majorIngredientOne;
		this.majorIngredientTwo = majorIngredientTwo;
		this.majorIngredientThree = majorIngredientThree;
		this.weight = weight;
		this.price = price;
		this.insertionDate = new Date();
	}

	//function returns name of the pizza
	public String getPizzaName() {
		return pizzaName;
	}

	//function sets name of the pizza
	public void setPizzaName(String pizzaName) {
		this.pizzaName = pizzaName;
	}

	//function returns size of the pizza in cms
	public int getSizeInCms() {
		return sizeInCms;
	}

	//function sets size of the pizza in cms
	public void setSizeInCms(int sizeInCms) {
		this.sizeInCms = sizeInCms;
	}

	//function returns major ingredient 1 of pizza
	public String getMajorIngredientOne() {
		return majorIngredientOne;
	}

	//function sets major ingredient 1 of pizza
	public void setMajorIngredientOne(String majorIngredientOne) {
		this.majorIngredientOne = majorIngredientOne;
	}

	//function returns major ingredient 2 of pizza
	public String getMajorIngredientTwo() {
		return majorIngredientTwo;
	}

	//function sets major ingredient 2 of pizza
	public void setMajorIngredientTwo(String majorIngredientTwo) {
		this.majorIngredientTwo = majorIngredientTwo;
	}

	//function returns major ingredient 3 of pizza
	public String getMajorIngredientThree() {
		return majorIngredientThree;
	}

	//function sets major ingredient 3 of pizza
	public void setMajorIngredientThree(String majorIngredientThree) {
		this.majorIngredientThree = majorIngredientThree;
	}

	//function returns the weight of pizza
	public float getWeight() {
		return weight;
	}

	//function sets the weight of pizza
	public void setWeight(float weight) {
		this.weight = weight;
	}

	//function returns price of pizza
	public float getPrice() {
		return price;
	}

	public Date getInsertionDate() {
		return insertionDate;
	}

	//function prints the procedure of preparation of pizza
	public void preparation() 
	{ 
		System.out.println("\nProcedure of preparation of pizza " + this.pizzaName + "::");
		System.out.println("Step 1: Use dough of " + this.weight + " gms and mould it into a circular shape of radius " + this.sizeInCms + " centimeters");
		System.out.println("Step 2: Add ingredients " + this.majorIngredientOne + ", " + this.majorIngredientTwo + " and " + this.majorIngredientThree);
		System.out.println("Step 3: Bake for 15 mins");
		System.out.println("Step 4: Serve");
	}

	//Overriding toString of super class to show details of pizza
	@Override
	public String toString() {
		return "Pizza [pizzaName=" + pizzaName + ", sizeInCms=" + sizeInCms + ", majorIngredientOne="
				+ majorIngredientOne + ", majorIngredientTwo=" + majorIngredientTwo + ", majorIngredientThree="
				+ majorIngredientThree + ", weight=" + weight + ", price=" + price + ", insertionDate=" + insertionDate + "]";
	}

	//Overriding hashCode function that returns the hashCode as the hash code of the name of pizza
	@Override
	public int hashCode()
	{
		return this.pizzaName.hashCode();
	}
	
	//Overriding equals function that returns that pizza objects are equal if their names are matching
	@Override
	public boolean equals(Object object)
	{
		Pizza pizza = (Pizza)object;
		if(this.pizzaName.equals(pizza.pizzaName))
			return true;
		return false;
	}
	
	//Overriding compareTo method of Comparable interface
	@Override
	public int compareTo(Pizza pizza) {
		return this.pizzaName.compareTo(pizza.pizzaName);
	}
}
