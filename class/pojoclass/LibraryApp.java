class Book   //Books
{
	private int id;
	private String name;
	private String author;
	public int getId()
	{
		return id;
	}
	public void setId(int id)
	{
		this.id=id;
	}
	public String getName()
	{
		return name;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public String getAuthor()
	{
		return author;
	}
	public void setAuthor(String author)
	{
		this.author=author;
	}
}
class Library
{
	private Book books[];
	public void addNewBook(Book ...book)
	{
		books=book;
	}
	public void show()
	{
		for(int i=0; i<books.length;i++)
		{
			System.out.println(books[i].getId()+"\t"+books[i].getName()+"\t"+books[i].getAuthor());
		}
	}
}

public class LibraryApp
{
	public static void main(String [] x)
	{
		Library lib=new Library();
		Book b1=new Book();
		b1.setId(1);
		b1.setName("Let Us C");
		b1.setAuthor("Yashwant Kanetkar");
		Book b2=new Book();
		b2.setId(2);
		b2.setName("JAVA");
		b2.setAuthor("khalid mugal");
		Book b3=new Book();
		b3.setId(3);
		b3.setName("ANSI C");
		b3.setAuthor("Balaguru Swami");
		lib.addNewBook(b1,b2,b3);
		lib.show();
	}
}