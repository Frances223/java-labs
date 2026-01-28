/*
CinemaSnackBarApp.java
F Frances
27.01.2026
*/

import java.util.Scanner;
public class CinemaSnackBarApp{
	public static void main (String args[]){

	//Declare and assign Variables
	String name="";
	int popcornAmmount=0;
	int softDrinkAmmount=0;
	int chocolateAmmount=0;
	int nachosAmmount=0;

	final double POPCORN=3.50;
	final double SOFTDRINK=2.20;
	final double CHOCOLATE=1.80;
	final double NACHOS=4.00;

	double totalCost=0;

	//Objects
	Scanner Keyboard=new Scanner (System.in);

	//Input
	System.out.println("Welcome, what is your name? ");
	name=Keyboard.nextLine();

	System.out.println("How many Popcorns do you want? ");
	popcornAmmount=Keyboard.nextInt();

	System.out.println("How many Soft Drinks do you want? ");
	softDrinkAmmount=Keyboard.nextInt();

	System.out.println("How many Chocolates do you want? ");
	chocolateAmmount=Keyboard.nextInt();

	System.out.println("How many Nachos do you want? ");
	nachosAmmount=Keyboard.nextInt();

	//Process - Calculation
	totalCost= (POPCORN*popcornAmmount)+(SOFTDRINK*softDrinkAmmount)+(CHOCOLATE*chocolateAmmount)+(NACHOS*nachosAmmount);

	//Output
	System.out.println("Hello "+name+" your total is: "+totalCost+" euros");

	}
}