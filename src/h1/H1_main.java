package h1;

import java.util.Scanner;

public class H1_main {

	public static void main(String[] args) {
		
		Scanner Zone = new Scanner(System.in);
		System.out.println("In welchen Zonen fahren sie?");
		int zone = Zone.nextInt();
		
		double price = 0;
		
		price = 2;	
		
		
		switch(zone) {
		case 0:
			System.out.println("Bitte geben sie eine gültige Zone ein");
			break;
		case 1:
			System.out.println("Das Ticket kostet: "+ price);
			break;
		case 2:
			double price2 = price + 0.35;
			System.out.println ("Das Ticket kostet: " + price2);
			break;
		case 3:
			double price3 = price + 0.85; 
			System.out.println("Das Ticket kostet: " + price3);
			break;
		case 4: 
			double price4 = price + 0.85;
			System.out.println("Das Ticket kostet: " + price4);
			break;
		case 5:
			double price5 = price + 1.55;
			System.out.println("Das Ticket kostet: "+price5);
			break;
		default:
			double price6plus = price + 2.00;
			System.out.println("Das Ticket kostet: "+ price6plus);
		
		}
	}
		
}
