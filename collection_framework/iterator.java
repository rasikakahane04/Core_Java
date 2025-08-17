import java.util.*;

class Demo
{
	public static void main(String args[])
	{
		ArrayList al=new ArrayList();

		al.add("aaa"); 
       		al.add("bbb"); 
        	al.add("ccc");


		System.out.println(al);

		Iterator itr = al.iterator();

		while(itr.hasNext())
		
		{
			String str = (String)itr.next();
			if(str.equals("ccc"))
			{
				itr.remove();
			}
			else
			{
				System.out.println(str);
			}
		}
	}
}

