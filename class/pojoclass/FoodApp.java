/*
Q5. Problem  
Write a java to Create class name as Food with using data memberfid,fname,fprice,
 fcategory using do while and switch case.
create array of object of size 5 ,store the food details in it and perform following 
operations.
	
	1 : Add All Food details.
	2 : Display All Food details.
	3 : Display Bill Details :
		1 :  Bill Without Gst.
		2 : Bill With 18% Gst.
*/

import java.util.*;
class Food 
{
	private int memberfid;
	private String fname;
	private int fprice;
	private String fcategory;
	
	public void setMemberFid(int memberfid)
	{
		this.memberfid=memberfid;
	}
	public int getMemberFid()
	{
		return memberfid;
	}
	
	public void setFname(String fname)
	{
		this.fname=fname;
	}
	public String getFname()
	{
		return fname;
	}
	
	public void setFprice(int fprice)
	{
		this.fprice=fprice;
	}
	public int getFprice()
	{
		return fprice;
	}
	
	public void setFcategory(String fcategory)
	{
		this.fcategory=fcategory;
	}
	public String getFcategory()
	{
		return fcategory;
	}
	void Display()
	{
		System.out.println("Id:  "  +memberfid+  " Name:  "  +fname+ "Price:  "  +fprice+ "Fcategory:  "  +fcategory);
	}
}
public class FoodApp
{
	public static void main(String [] x)
	{
		Scanner sc=new Scanner(System.in);
		Food f1[]=new Food[2];
		int count=0;
		int choice;
		do
		{
			System.out.println("--------Menu--------");
			System.out.println("1. Add All Food Details");
			System.out.println("2. Display All Food details.");
			System.out.println("3. Display Bill Details");
			System.out.println("4. Exit");
			System.out.println("Enter your choice");
			choice=sc.nextInt();
			
			switch(choice)
			{
				case 1:
					if(count<f1.length)
					{
						System.out.println("Enter food Id");
						int memberfid=sc.nextInt();
						System.out.println("Enter food name");
						String fname=sc.next();
						System.out.println("Enter food price");
						int fprice=sc.nextInt();
						System.out.println("Enter food category");
						String fcategory=sc.next();
						
						Food food=new Food();
						food.setMemberFid(memberfid);
						food.setFname(fname);
						food.setFprice(fprice);
						food.setFcategory(fcategory);
						f1[count]=food;
						count++;
						System.out.println("Food Added Successfully");
					}
					else
					{
						System.out.println("Food List is Full");
					}
					break;
					
				
				case 2:
					if(count==0)
					{
						System.out.println("No Food Add yet!");
					}
					else
					{
						System.out.println("----------Food Details-----------");
						for(int i=0; i<count;i++)
						{
							f1[i].Display();
						}
						System.out.println();
					}
				case 3:
					if(count==0)
					{
						System.out.println("No Food Added yet");
					}
					else{
				
						double total=0;
						for(int i=0; i<count; i++)
						{
							total+=f1[i].getFprice();
						}
						System.out.println("1. Bill Without GST");
						System.out.println("2. Bill with 18% GST");
						System.out.print("Enter option:");
						int billChoice=sc.nextInt();
						switch(billChoice)
						{
							case 1:
								System.out.println("Total Bill Without Gst;  "+total);
								break;
							case 2:
								double gst=total*0.18;
								double finalBill=total+gst;
								System.out.println("Total Bill GST(18%): " +finalBill);
								break;
							default:
								System.out.println("Invalid option!");
						}
					}
					break;
				case 4:
					System.out.println("Exiting Program...");
					break;
				default:
					System.out.println("Invalid Choice! Try again");
			}
		}while(choice!=4);
	}
}		