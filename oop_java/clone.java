class demo implements Cloneable

{
	int a;
	int b;
	demo(int a , int b)
	{
		this.a=a;
		this.b=b;
	}

	demo(demo ref)
	{
		ref.a=50;
		ref.b=70;
	}
	
	public static void main(String args[])  throws CloneNotSupportedException
	{
		demo d1=new demo(10,20);
		demo d2 = (demo) d1.clone();

		System.out.println("Original Object: a = " + d1.a + ", b = " + d1.b);
        System.out.println("Cloned Object: a = " + d2.a + ", b = " + d2.b);

	}
}