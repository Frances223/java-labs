/*
Carpet.java
F Frances
28.01.2026
*/

import java.util.Scanner;
public class Carpet {
    public static void main (String args[]){ 

        //Declare and assign Variables
        double length=0.0;
        double width=0.0;
        final double PRICEPMETER=10.00;
        double area=0.0;
        double totalCost=0.0;

        //Objects
        Scanner Keyboard;
        Keyboard=new Scanner(System.in);

        //Input
        System.out.println("Enter the length of the room in meters: ");
        length=Keyboard.nextDouble();

        System.out.println("Enter the width of the room in meters: ");
        width=Keyboard.nextDouble();

        //Process - Calculation
        area=length*width;
        totalCost=area*PRICEPMETER;

        //Output
        System.out.println("The area of the room is: "+area+" square meters");
        System.out.println("The total cost to carpet the room is: "+totalCost+" euros");

        Keyboard.close();
    }
}
