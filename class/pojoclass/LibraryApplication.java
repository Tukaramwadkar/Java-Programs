
import java.util.*;
class Library
{
	private int accession;
	private String title;
	private  String author;
	private int price;
	
	public void setAccession(int accession)
	{
		this.accession=accession;
	}
	public int getAccession()
	{	
		return accession;
	}
	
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
public class LibraryApplication
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		Library lib[]=new Library[2];
		
		do
		{
			System.out.println("-------------Menu--------------");
			System.out.println("1.Add Book Details");
			System.out.println("2.Display All Book Details");
			System.out.println("3.Display List of Book of Given author");
			System.out.println("4. Display list the title of specific book");
			System.out.println("5. Display list count of the book in the library");
			System.out.println("6.Display list the books in the ascending order of accession number.");
			System.out.println("7. Update book details by title of book.");
			System.out.println("8. Delete book details by price.");
			System.out.println("9. Display the price range between 100 to 500.");
			System.out.println("10. Exit The Code.");
			
			System.out.println("Enter oyur choice:");
			int choice=sc.nextInt();
			
			switch(choice)
			{
				case 1:
					System.out.println("------Enter book details-----");
					for(int i=0; i<lib.length; i++)
					{
						
						System.out.println("Enter accession number of book");
						int accession=sc.nextInt();
						System.out.println("Enter title of book");
						String title=sc.next();
						System.out.println("Enter author name of book");
						String author=sc.next();
						System.out.println("Enter price of book");
						int price=sc.nextInt();
						
						lib[i]=new Library();
						lib[i].setAccession(accession);
						lib[i].setTitle(title);
						lib[i].setAuthor(author);
						lib[i].setPrice(price);
						
						System.out.println("details add sucessfully");
					}
					break;
				case 2:
					System.out.println("-----------Showing Data-----------------------");
					System.out.println("Accession_ number   Title     Author   Price");
					for(int i=0;i<lib.length; i++)
					{
						System.out.println(lib[i].getAccession()+"     "+lib[i].getTitle()+"     "+lib[i].getAuthor()+"    " +lib[i].getPrice());
					}
					break;
				case 3:
					System.out.println("------------------------------------");
					System.out.println("Enter author name you want find book");
					String authors=sc.nextLine();
					System.out.println("Author         Title");
					for(int i=0; i<lib.length; i++)
					{
						if(lib[i].getAuthor()==authors)
						{
							System.out.println(authors+"     "+lib[i].getTitle());
						}
					}
					break;
				default:
					System.out.println("Invalid Choice! Try again");
			}
		}while(true);
	}
}
				


		
	
	
	