class Outer
{
	void fun()
	{
		int a=10;

		class Inner	
		{
			void gun()
			{
				System.out.println(a);
			}
		}

		Inner iref=new Inner();	
	
		public static void main(String args[])
		{
			Outer oref = new Outer();
		}
	}
}