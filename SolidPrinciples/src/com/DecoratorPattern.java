package com;

interface Pizza{
	void description();
	int  price();
}

class SmallPizza implements Pizza{
	public void description() {
		System.out.println("This is small pizza");
	}
	public int price() {
		return 50;
	}
}

class MediumPizza implements Pizza{
	public void description() {
		System.out.println("This is medium pizza");
	}
	public int price() {
		return 100;
	}
}
class LargePizza implements Pizza{
	public void description() {
		System.out.println("This is large pizza");
	}
	public int price() {
		return 150;
	}
}

abstract class PizzaDecorator implements Pizza{
	public Pizza pizza;
	
	public PizzaDecorator(Pizza pizza) {
		this.pizza=pizza;
	}
	public void description() {
		pizza.description();
	}
	public int price() {
		return pizza.price();
	}
}

class AddCheese extends PizzaDecorator{
	public AddCheese(Pizza pizza) {
		super(pizza);
	}
	public void description() {
		System.out.println("These extra layered with Cheese Pizza " );;
	}
	public int price() {
		return pizza.price()+50;
	}
}
class AddChicken extends PizzaDecorator{
	public AddChicken(Pizza pizza) {
		super(pizza);
	}
	public void description() {
		System.out.println("These extra layered with chicken Pizza");;
	}
	public int price() {
		return pizza.price()+100;
	}
}
class AddPanner extends PizzaDecorator{
	public AddPanner(Pizza pizza) {
		super(pizza);
	}
	public void description() {
		System.out.println("These extra layered with Panner Pizza");;
	}
	public int price() {
		return pizza.price()+80;
	}
}

public class DecoratorPattern {
	public static void main(String args[]) {
		 Pizza pizza = new LargePizza();
	        System.out.println("Base Pizza:");
	        pizza.description();
	        System.out.println("Price: ₹" + pizza.price());
	        System.out.println("--------------------");

	        // Add cheese
	        pizza = new AddCheese(pizza);
	        System.out.println("After adding Cheese:");
	        pizza.description();
	        System.out.println("Price: ₹" + pizza.price());
	        System.out.println("--------------------");

	        // Add Paneer
	        pizza = new AddPanner(pizza);
	        System.out.println("After adding Paneer:");
	        pizza.description();
	        System.out.println("Price: ₹" + pizza.price());
	        System.out.println("--------------------");

	        // Add Chicken
	        pizza = new AddChicken(pizza);
	        System.out.println("After adding Chicken:");
	        pizza.description();
	        System.out.println("Price: ₹" + pizza.price());
	}
}
