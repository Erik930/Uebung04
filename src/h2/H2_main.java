package h2;

import java.util.Scanner;

public class H2_main {

	public static void main(String [] args) {
		
		Scanner Input = new Scanner (System.in);
		System.out.println("Bitte geben Sie 0,1,10 oder 11 ein");
		int input = Input.nextInt();
		while (input != 0 && input != 1 && input != 10 && input != 11){
			System.out.println("Bitte gebe eine der folgenden Zahlen ein: 0,1,10 oder 11");
			Input = new Scanner (System.in);
			input = Input.nextInt();
		} 
		boolean x = (input == 10 || input == 11);
		boolean y = (input == 11 || input == 1);
		boolean E1 = (x == true);
		boolean E2 = (y == true);
		boolean E3 = (x != y);
		boolean a = (E1 && E2);
		boolean b = (E1 || E2);
		boolean c = (x == true && y == false || x == false && y == false);
		
		System.out.println("x: "+x);
		System.out.println("y: "+y);
		System.out.println("a: "+a);
		System.out.println("b: "+b);
		System.out.println("c: "+c);
		
	}
}
