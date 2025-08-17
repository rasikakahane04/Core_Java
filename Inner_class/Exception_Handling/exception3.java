class Demo implements Cloneable
{
	public static void main(String args[])
	{
		Demo d1 = new Demo();
		Demo d2 = (Demo)d1.clone();
	}
}
