/*      Q 3 Write a menu-driven program using switch and do-while to perform operations on a 
single character: 
1. Check if the character is an alphabet. 
2. If alphabet, check vowel or consonant. 
3. If digit, check even or odd. 
4. Convert uppercase to lowercase or vice versa. 
5. Exit the program
*/

import java.util.*;
public class CharacterOperation
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		char choice;
		do
		{
			System.out.println("-------character operation Menu------");
			System.out.println("1. Check if alphabet and vowel/consonant");
			System.out.println("2. check if digit and even/odd");
			System.out.println("3. convert uppercase to lowercase or vice versa");
			System.out.println("4. Exit");
			
			System.out.println("Enter your choice");
			int option=sc.nextInt();
			
			switch(option)
			{
				case 1: System.out.println("Enter a character:");
						choice=sc.next().charAt(0);
						if((choice>='A' && choice<='Z') || (choice>='a' && choice<='z'))
						{
							System.out.println(choice+ " is an alphabet");
							
							if(choice=='A' || choice=='E' || choice=='I' || choice=='O'|| choice=='U' ||
							     choice=='a'|| choice=='e' || choice=='i'|| choice=='o' || choice=='u')
							{
								System.out.println(choice+ " is vowels");
							}
							else
							{
								System.out.println(choice+ " is consonant");
							}
						}
						else
						{
							System.out.println(choice+ " is not an alphabet");
						}
						break;
				case 2:System.out.println("Enter digit here");
						int digit=sc.nextInt();
						if(digit%2==0)
						{
							System.out.println("digit is even");
						}
						else
						{
							System.out.println("Digit is odd");
						}
						break;
					
				case 3:System.out.println("Enter a character:");
						choice= sc.next().charAt(0);
						if(choice>='A' && choice <='Z')
						{
							System.out.println("Uppercase " +choice+ "converted to lowercase:" +(char)(choice +32));
						}
						else if(choice >='a' && choice <='z')
						{
							System.out.println("Lowercase" +choice+ " converted to uppercase :" +(char)(choice-32));
						}
						else
						{
							System.out.println(choice + " is not an alphabets:");
						}
						break;
						
				case 4:System.out.println("Exiting program.....!");
			
						break;
			}
			
		}
		while(true);
	}
}
						
					
						
						
				
						

								
								
						