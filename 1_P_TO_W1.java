class Demo
{
    int a = 30;
    public String toString()
    {
        return this.a+"";
    }
	public static void main(String args[ ])
	{
		Integer iref1 = new Integer(10);
		Integer iref2 = Integer.valueOf(20);
		Demo d = new Demo ();
		
		System.out.println(iref1.toString());
        System.out.println(d.toString());
	}

		
}
			
			


	
    

