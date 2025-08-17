class Demo
{
	
	public static void main(String args[])
	{
		int c=0;
		try
		{
			int a=Integer.parseInt(args[0]);
			int b=Integer.parseInt(args[1]);
			int c=a/b;
		}
		catch(ArrayIndexOutofBoundException aeoobe)
		{
			aeoobe.printStackTrace();
			System.out.println("enter 2 values");
		}
		
		catch(NumberFormatException nfe)
		{
			nfe.printStackTrace();
			System.out.println("Enter both value should be int");
		}
		
		catch(ArithmeticException ae)
		{
			ae.printStackTrace();
			System.out.println("b should be not 0");
		}

		System.out.println(c);
	}
}