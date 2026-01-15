/*
Example: WAP to create Billing Application using a array object and variable argument 
concept  
We have following classes  
1. Product: this is the pojo class for store product info and product contain 
id,name,qty,rate,company name  
2. Customer: this class can store data of customer which contain id , name , email, 
contact ,address 
3. Shop : contain following methods  
void addProducts(Product …p): this function can accept product info at least 5  
Product [] getProducts(): this function can return product class array  
void calBill(Customer cust,Product …p): this function accept customer and product 
info and calculate its bill and show bill using a following format

*/

import java.util.Scanner;
class Product
{
	private int id;
	private String name;
	private int qty;
	private int rate;
	private String companyname;
	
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
	public int getQty()
	{
		return qty;
	}
	public void setQty(int qty)
	{
		this.qty=qty;
	}
	public int getRate()
	{
		return rate;
	}
	public void setRate(int rate)
	{
		this.rate=rate;
	}
	
	public void setCompanyName(String companyname)
	{
		this.companyname=companyname;
	}
	public String getCompanyName()
	{
		return companyname;
	
	}
}
class Customer
{
	private int id;
	private String name;
	private String email;
	private int contact;
	private String address;
	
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
	public String  getEmail()
	{
		return email;
	}
	public void setEmail(String email)
	{
		this.email=email;
	}
	public int getContact()
	{
		return contact;
	}
	public void setContact(int contact)
	{
		this.contact=contact;
	}
	public String getAddress()
	{
		return address;
	}
	public void setAddress(String address)
	{
		this.address=address;
	}
}
	
class Shop
{
	private Product p[];
	void addProducts(Product ...p)
	{
		this.p=p;
	}
	public void cal(Customer c)
	{
		System.out.println(c.getName()+" " +c.getAddress()+" "+c.getContact()+" "+c.getEmail());
		System.out.println("name    id     qty      rate      cname     total");
		int total=0;
		int finalTotal=0;
		for(int i=0;i<p.length;i++)
		{
			 total =p[i].getQty()*p[i].getRate();
			 finalTotal=total+finalTotal;
			 System.out.println(p[i].getName()+"     " +p[i].getId()+"      " +p[i].getRate()+"     " +p[i].getCompanyName()+"     " +total);
		}
		System.out.println("------------------------------");
		System.out.println("finalTotal----"+ finalTotal);
		
		
		
		
	}
}
public class BillApplication
{
   public static void main(String x[])
   {
	   Product p[]=new Product[1];
	   for(int i=0;i<p.length;i++)
	   {
		   p[i]=new Product();
		   
		   System.out.println("Enter  name, companyname,id  ,qty,  rate,");
		   Scanner sc=new Scanner(System.in);
		   
		   String name=sc.nextLine();
		  String companyname=sc.nextLine();

		   
		   int id=sc.nextInt();
		   
		   int qty=sc.nextInt();
		   int rate=sc.nextInt();
		   
		   
		   p[i].setName(name);
		   p[i].setId(id);
		  
		   p[i].setQty(qty);
		   p[i].setRate(rate);
		   p[i].setCompanyName(companyname);
		}
	    Shop s=new Shop();
		s.addProducts(p);
		 
		Customer c=new Customer();
		c.setId(1);
		c.setName("tukaram");
		c.setEmail("tukram123gmail.com");
		c.setContact(4333344);
		c.setAddress("Wai");
   
		s.cal(c);
	
   
   }
}