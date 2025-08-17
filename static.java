class Demo
{
	static
	{
		System.out.println("Demo static block");
	}
	static int fun()
	{
		System.out.println("Demo static fun method");
		return(10);

	}
	static int a = fun();	
}
class Test
{
	public static void main(String args[])throws Exception
	{
		System.out.println("Test main method");
		Class.forName("Demo");
	}
	static
	{
		System.out.println("Test static block");	
	}
}
		