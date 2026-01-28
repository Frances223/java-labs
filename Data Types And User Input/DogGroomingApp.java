/*
DogGroomingApp.java
F Frances
27.01.2026
*/

import java.util.Scanner;
public class DogGroomingApp{
	public static void main (String args[]){

	//Declare and assign Variables
	String name="";
	String dogName="";
	int cutWashAmmount=0;
	int exerciseAmmount=0;
	final double CUTWASH=15.00;
	final double EXERCISE=20.00;
	double totalCost;


	//Objects
	Scanner Keyboard=new Scanner (System.in);

	//Input
	System.out.println("Welcome, what is your name? ");
	name=Keyboard.nextLine();

	System.out.println("What is your dog's name? ");
	dogName=Keyboard.nextLine();

	System.out.println("How may Cut & Washes do you want? ");
	cutWashAmmount=Keyboard.nextInt();//for integers always use "next.Int"

	System.out.println("How may Exercises do you want? ");
	exerciseAmmount=Keyboard.nextInt();

	//Process - Calculation
	totalCost= (CUTWASH*cutWashAmmount)+(EXERCISE*exerciseAmmount);

	//Output
	System.out.println("Hello "+name+" and "+dogName+" your total is: "+totalCost+" euros");

	Keyboard.close();



	}
}