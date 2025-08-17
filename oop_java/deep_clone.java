class Address implements Cloneable
{
	int lane_no;
	int house_no;
	String area;

	Address(int lane_no,int house_no,String area)
	{
		this.lane_no=lane_no;
		this.house_no=house_no;
		this.area=area;
	}

	public String toString()
	{
		return this.lane_no+ " " + this.house_no + " " + this.area;
	}

	
	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
}

class Student implements Cloneable
{
	int roll_no;
	String name;
	Address add;

	public String toString()
	{
		return this.roll_no  + " " + this.name + " " + add.toString();
	}

	Student(int roll_no,String name,Address add)
	{
		this.roll_no=roll_no;
		this.name=name;
		this.add=add;
	}

	public Object clone() throws CloneNotSupportedException
	{
		Student s = (Student)super.clone();
		s.add = (Address)add.clone();
		return s;
	}

}

class Demo
{
	public static void main(String args[]) throws CloneNotSupportedException
	{
		Student s1=new Student(1,"Rasika",new Address(21,5,"Sangamner"));
	
		System.out.println(s1);
	

		Student s2=(Student)s1.clone();
		System.out.println(s2);

		s1.roll_no=100;
		s2.name="Sakshi";
		s1.add.house_no=200;
		System.out.println(s1);
		System.out.println(s2);

	}
}



	
	