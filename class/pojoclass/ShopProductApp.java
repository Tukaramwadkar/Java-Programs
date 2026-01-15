// Example for shop and product

class Product
{
	private String  name;
	private int id;
	private int price;
	private String comp;
	
	public void setName(String name)
	{
		this.name=name;
	}
	public  String getName()
	{
		return name;
	}
	public void setId(int id)
	{
		this.id=id;
	}
	public void setPrice(int price)
	{
		this.price=price;
	}
	public int getPrice()
	{
		return price;
	}
	public void setComp(String comp)
	{
		this.comp=comp;
	}
	public String getComp()
	{
		return comp;
	}
}
class Shop
{
	private Product prod;
	void addNewProduct(Product prod)
	{
		this.prod=prod;
	}
	void showProduct()
	{
		int prodId=prod.getId();
		String prodName=prod.getName();
		int price=prod.getPrice();
		String comp=prod.getComp();
		System.out.println(prodId+ "\t" +prodName+ "\t" +price+ "\t" +comp);
	}
}
public class ShopProductApp
{
	public static void main(String [] x)
	{
		Shop s=new Shop();
		Product p1=new Product();
		p1.setName("Tv");
		p1.setId(1);
		p1.setPrice(50000); 
		p1.setComp("LG"); 
		s.addNewProduct(p1); 
		s.showProduct();
	}
}