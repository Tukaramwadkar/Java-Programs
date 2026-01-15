/*
9. Product Discount Calculation
Task:
 Create a Product class with fields: name, price, and discountPercentage.
 In the main method:
Create a Product object.
Calculate the discounted price and print the result.
Explanation:
 This teaches applying percentages and using object fields.
*/
import java.util.*;
class Product
{
	private String name;
	private  int price;
	private int discount;
	
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	
	public void setPrice(int price)
	{
		this.price=price;
	}
	public int getPrice()
	{
		return price;
	}
	
	public void setDiscount(int discount)
	{
		this.discount=discount;
	}
	public int getDiscount()
	{
		return discount;
	}
	double getDiscountPrice()
	{
		return price-(price*discount/100);
	}
	
}
public class ProductApp
{
	public static void main(String [] x)
	{
		Product p1[]=new Product[2];
		for(int i=0; i<p1.length; i++)
		{
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter Product: Name price  Discount");
			p1[i]=new Product();
			String name=sc.nextLine();
			int price=sc.nextInt();
			int discount=sc.nextInt();
			
			p1[i].setName(name);
			p1[i].setPrice(price);
			p1[i].setDiscount(discount);
			
		}
		System.out.println("===================================================");
		System.out.println("Name       Price       Discount      DiscountPrice");
		for(int i=0;i<p1.length; i++)
		{
			System.out.println(p1[i].getName()+"         "+p1[i].getPrice()+"         "+p1[i].getDiscount()+"        "+p1[i].getDiscountPrice());
		}
	}
}