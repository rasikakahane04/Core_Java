class Student
{
	private int roll;
	private String name;
	private String address;
	
	public int getroll()
	{
	return this.roll;
	}
	public void setroll(int roll)
	{
	this.roll=roll;
	}
	
	public String getname()
	{
	return this.name;
	}
	public void setname(int name)
	{
	this.name=name;
	}

	public String getaddress()
	{
	return this.address;
	}
	public void setroll(int address)
	{
	this.address=address;
	}

	
	public string tostring()
	{
		return this.roll+" "+this.name+" "+this.address;
	}
}

class Sample
{
	public static void main(String args[])
	{
		student Rasika=new student(1,"Rasika","Sangamner");

		System.out.println(rasika);
	}
}