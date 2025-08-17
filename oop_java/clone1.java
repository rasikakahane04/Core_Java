class demo implements Cloneable
{
	int a;
	int b;
	
	demo(int a,int b)
	{
		this.a=a;
		this.b=b;
	}

	public Object clone() throws CloneNotSupportedException
	{
		return super.clone();
	}
}

class Test
{

	public static void main(String args[]) throws CloneNotSupportedException
	{
		demo d1=new demo(10,20);
		demo d2=(demo)d1.clone();

		System.out.println(d1,a);

	}
}