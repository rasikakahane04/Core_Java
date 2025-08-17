class Demo
{
	public static void main(String args[])
	{
		int a=10;
		int result=0;

		for(int i=-1;i<10;i++)
		{
			try
			{
			result = a/i;
			}
			catch(ArithmeticException ae)
			{
				//System.out.println(ae.toString());	
				System.out.println(ae.getMessage());
			}
			
		}
	}
}
