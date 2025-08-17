class Demo
{
	public static void main(String args[])
	{
		/*int a=10;
		int result=0;*/
		
		/*try{
			for(int i=-10;i<10;i++)
			{
				result=a/i;
				System.out.println(result);
			}
		}
		
		catch(ArithmeticException ae)
		{
			System.out.println("1");
			System.out.println("2");
			System.out.println("3");
			System.out.println("4");
			System.out.println("5");
		}*/

	
			/*for(int i=-10;i<10;i++)
			{
				try
				{
					result=a/i;
				}
				catch(ArithmeticException ae)
				{

				}
				System.out.println(result);
		
			}
	
			System.out.println("1");
			System.out.println("2");
			System.out.println("3");
			System.out.println("4");
			System.out.println("5");*/

			try
			{
				Class.forname("Test");
			}
			catch(ClassNotFoundException cnfe)
			{
				cnfe.printStackTrace();
			}
			
			System.out.println("End Of Program");
	}

class Test
{
}
}