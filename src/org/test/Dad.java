package org.test;
//child class
public class Dad implements Mom,Son {

	@Override
	public void amountToSon() {
	System.out.println("Amount to son "+"Rs.5000");
		
	}

	@Override
	public void purchase() {
		System.out.println("Purchase to Son "+"Rs.2000");
		
	}

	@Override
	public void expences() {
	System.out.println("Expence to Son "+"Rs.3000");
		
	}

	@Override
	public void amountToMom() {
	System.out.println("Amount to Mom "+"Rs.10000");
		
	}

	@Override
	public void cooking() {
	System.out.println("For Cooking Expenses "+"Rs.4500");
		
	}

	@Override
	public void homeNeeds() {
	System.out.println("Home Needs "+"Rs.6500");
		
	}
public static void main(String[] args) {
	Dad d=new Dad();
	d.amountToSon();
	d.purchase();
	d.expences();
	d.amountToMom();
	d.cooking();
	d.homeNeeds();
	
}
}
