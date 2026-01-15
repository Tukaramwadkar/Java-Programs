/*
6. Food Item Price Comparison
Task:
 Create a FoodItem class with fields: name and price.
 In the main method:
Create two FoodItem objects.
Compare their prices and print the name of the cheaper food item.
Explanation:
 This helps understand comparison logic with custom objects.
 */
 
class FoodItem
{
	private String name;
	private int price;
	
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
	public void showDetails()
	{
	System.out.println("Food:" +name+ ", Price:" +price);
	}
}

public class FoodItemApp
{
	public static void main(String [] x)
	{
		FoodItem f1=new FoodItem();
		
		f1.setName("Pizza");
		f1.setPrice(200);
		
		FoodItem f2=new FoodItem();
		f2.setName("Burger");
		f2.setPrice(300);
		
		System.out.println("Available Food items:");
		f1.showDetails();
		f2.showDetails();
		System.out.println("----------------------------------");
		
		if(f1.getPrice()<f2.getPrice())
		{
			System.out.println("Cheaper price fooditem is:" +f1.getName());
		}
		else if(f2.getPrice()<f1.getPrice())
		{
			System.out.println("cheaper price fooditem is:" +f2.getName());
		}
		else
		{
			System.out.println("no one cheaper price food");
		}
	}
}
		
	