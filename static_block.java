class Demo
{
	static int a = fun( );

	static 
	{
		System.out.println("Demo Static block executed ");
	}

	static int fun ( )
	{
		System.out.println("Static Variable executed ");
		return 10;
	}
}

class Test
{
	public static void  main(String[ ] args) throws Exception
	{
		System.out.println("Test Main Method Executed");
		Class.forName("Demo");
	}
}

