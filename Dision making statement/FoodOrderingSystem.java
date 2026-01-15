//Q60. Create a Java program to simulate a basic food ordering system using switch: 
//1: Burger 
//2: Pizza 
// 3: Pasta 
// 4: Sandwich 
// Display the price for the selected item. 
//Explanation: 
// Switch on food item number. Print item name and price. Default for invalid selection. 


import java.util.*;
public class FoodOrderingSystem
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("choice the number(1-4)");
		int choice=sc.nextInt();
		
		switch(choice)
		{
		case 1:
			System.out.println("(Burger) price: 100 Rs");
			break;
		case 2:
			System.out.println("(Pizza) price: 150 Rs");
			break;
		case 3:
			System.out.println("(pasta) price: 200 Rs");
			break;
		case 4:
			System.out.println("(Sandwich) price: 90 Rs");
			break;
		default:
			System.out.println("Invalid selection");
		}
	}
	
}

//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac FoodOrderingSystem.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java FoodOrderingSystem
choice the number(1-4)
3
(pasta) price: 200 Rs

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java FoodOrderingSystem
choice the number(1-4)
2
(Pizza) price: 150 Rs

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java FoodOrderingSystem
choice the number(1-4)
4
(Sandwich) price: 90 Rs

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java FoodOrderingSystem
choice the number(1-4)
5
Invalid selection