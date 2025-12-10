package com;

interface CookingStrategy{
	void cook(String dish);
}

class Breakfast implements CookingStrategy{
	public void cook(String dish) {
		System.out.println("preparing breakfast : "+dish);
	}
}
class Lunch implements CookingStrategy{
	public void cook(String dish) {
		System.out.println("preparing Lunch with dal: "+dish);
	}
}
class Dinner implements CookingStrategy{
	public void cook(String dish) {
		System.out.println("preparing Dinner : "+dish);
	}
}
class Chef {
	public CookingStrategy cooking;
	public void CookingType(CookingStrategy cooking) {
		this.cooking=cooking;
	}
	public void cooking(String dish) {
		cooking.cook(dish);
	}
	
}
public class StrategyPattern {
   public static void main(String args[]) {
	   Chef chef=new Chef();
	   chef.CookingType(new Dinner());
	   chef.cooking("Biriyani");
   }
}
