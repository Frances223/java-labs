/*
IceCreamVan.java
F Frances
27.01.2026
*/
import java.util.Scanner;
public class IceCreamVan{
	public static void main (String args[]){

		//Declare and assign Variables
		String name="";
		int coneAmount=0;
		int iceCreamAmount=0;
		final double CONEPRICE=2.00;
		final double ICECREAMPRICE=1.00;
		double totalPrice=0.0;


		//Objects - or Scanner Keyboard=new Scanner (System.in);
		Scanner Keyboard;
		Keyboard=new Scanner(System.in);
		

		//Input
		System.out.println("What is your name? ");
		name=Keyboard.nextLine();

		System.out.println("How many Cones do you want? ");
		coneAmount=Keyboard.nextInt();

		System.out.println("How many Ice Creams do you want? ");
		iceCreamAmount=Keyboard.nextInt();

		//Process - Calculation
		totalPrice=(coneAmount*CONEPRICE)+(iceCreamAmount*ICECREAMPRICE);


		//Output
		System.out.println(name+" Your total is: "+totalPrice+" euros");

		Keyboard.close();




	}


}