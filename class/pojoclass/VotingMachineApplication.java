/*
Suppose consider we are working on voting application and we have classes 
1. Voter - this class can store the voter detail like as id,name and age  
2. VotingMachine  - this class accepts voter details and shows only voters whose age 
is more  than 18.  
3. VotingMachineApp: this class contains the main method.

*/

class Voter 
{
	private int id;
	private String name;
	private int age;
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
	public int getAge()
	{
		return age;
	}
	public void setAge(int age)
	{
		this.age=age;
	}
}
class VotingMachine
{
	private Voter voter[];
	void acceptVote(Voter ...voter)
	{
		this.voter=voter;
	}
	public void show()
	{
		for(int i=0; i<voter.length; i++)
		{
			if(voter[i].getAge()>18)
			{
				System.out.println(voter[i].getId() + "\t" + voter[i].getName() + "\t" + voter[i].getAge());
			}
		}
	}
}
public class VotingMachineApplication
{
	public static void main(String [] x)
	{
		VotingMachine vm=new VotingMachine();
		Voter v1=new Voter();
		v1.setId(1);
		v1.setName("Abc");
		v1.setAge(20);
		
		Voter v2=new Voter();
		v2.setId(2);
		v2.setName("xys");
		v2.setAge(17);
		
		Voter v3=new Voter();
		v3.setId(3);
		v3.setName("rff");
		v3.setAge(22);
		
		vm.acceptVote(v1,v2,v3);
		vm.show();
	}
}