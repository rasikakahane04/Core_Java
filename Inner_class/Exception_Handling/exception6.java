class Demo
{
	
	public static void main(String args[])
	{
		Demo d1=new Demo();
		try
		{
			d1.fun();
		}
		catch(NullPointerException npe)
		{
			npe.printStackTrace();
		}
		
		System.out.println("End Of Program");
	}

	Demo d;
	void fun()throws NullPointerException
	{
		d.gun();
	}

	void gun() 
	{
	
	}
}
	
	