import java.util.*;

class Demo
{
	public static void main(String args[])
	{
		Vector v = new Vector();

		v.add("aaa"); 
        	v.add("bbb"); 
        	v.add("ccc");

		System.out.println(v);

		Enumeration e = v.elements();

		while(e.hasMoreElements())
		{
			System.out.println(e.nextElement());
		}
	}
}

