// Q25.Write a java program to find the total number of notes in a given amount.   
                      
           
		   
		   
import java.util.*;
public class CurrencyNoteCount
{
	public static void main (String []x)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter amount here");
		int amount=sc.nextInt();
		
		int[] notes={2000,500,200,100,50,20,10,5,2,1};
		int count;
		
		
		for(int note:notes)
		{
			if (amount>=note)
			{
			count=amount/note;
			amount=amount%note;
			System.out.println(note+ ":" +count);
			}
		}
	}
}
		
		
//output
C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>javac CurrencyNoteCount.java

C:\Users\Tukaram Wadkar\Desktop\Java program\Dision making statement>java CurrencyNoteCount
Enter amount here
3450
2000:1
500:2
200:2
50:1
