// pojo class program

class Employee 
{
	private int id;
	private String name;
	private int sal;
	
	public void setId(int i)
	{
		id=i;
	}
	public int getId()
	{
		return id;
	}
	public void setName(String n)
	{
		name=n;
	}
	public String getName()
	{
		return name;
	}
	public void setSal(int s)
	{
		sal=s;
	}
	public int getSal()
	{
		return sal;
	}
}
public class PojoEmployeeApp
{
	public static void main(String [] x)
	{
		Employee emp=new Employee();
		emp.setId(1);
		emp.setName("Abc");
		emp.setSal(100000);
		
		System.out.println(emp.getId()+ "\t" +emp.getName()+ "\t" +emp.getSal());
	}
}
