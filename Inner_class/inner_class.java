class Outer
{
	class Inner
	{
		void fun()
		{		
			System.out.println("Inner fun");

		}
	}
}

class Sample
{
	public static void main(String args[])
	{
		Outer oref = new Outer();
		Outer.Inner iref=oref.new Inner();
		iref.fun();
	}
}

