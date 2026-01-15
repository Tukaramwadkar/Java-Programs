/*
 Library Book Management
Task:
 Create a Book class with fields: title, author, and price.
 In the main method:
Create two individual Book objects.
Compare the prices of the two books and print the title of the more expensive book.
Explanation:
 This task teaches object instantiation and accessing instance variables directly to perform comparisons.

*/

import java.util.*;
class Book
{
	private String title;
	private String author;
	private int price;
	
	public void setTitle(String title)
	{
		this.title=title;
	}
	public String getTitle()
	{
		return title;
	}
	public void setAuthor(String author)
	{
		this.author=author;
	}
	public String getAuthor()
	{
		return author;
	}
	public void setPrice(int price)
	{
		this.price=price;
	}
	public int getPrice()
	{
		return price;
	}
	
}
public class LibraryBookApp
{
	public static void main(String [] x)
	{
		Book bk[]=new Book[2];
		
		for(int i=0; i<bk.length; i++)
		{
			System.out.println("Enter Book: Title   Author    Price");
			bk[i]=new Book();
			Scanner sc=new Scanner(System.in);
			String title=sc.nextLine();
			String author=sc.nextLine();
			int price=sc.nextInt();
			
			bk[i].setTitle(title);
			bk[i].setAuthor(author);
			bk[i].setPrice(price);
			
			
		}
		System.out.println("Display all details");
		int max=bk[0].getPrice();
		for(int i=0; i<bk.length; i++)
		{
			if(bk[i].getPrice()>max)
			{
				 max=bk[i].getPrice();
				
			}
		}
		System.out.println("Expensive book is"+bk[max].getTitle());
	}
}