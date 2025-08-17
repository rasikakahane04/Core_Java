import java.util.*;

class Demo
{
	public static void main(String args[])
	{
	
	 LinkedList<String> l = new LinkedList<>();

	System.out.println("Add aaa: " + l.add("aaa")); 
        System.out.println("Add bbb: " + l.add("bbb")); 
        System.out.println("Add ccc: " + l.add("ccc"));

	l.addFirst("ddd"); 
        System.out.println("After addFirst('ddd'): " + l);

        l.addLast("eee");  
        System.out.println("After addLast('eee'): " + l);

	System.out.println(l.getFirst());
	System.out.println(l.getLast());
	System.out.println(l.removeFirst());
	System.out.println(l.removeLast());
	
	System.out.println("Get first element: " + l.getFirst());
        System.out.println("Get last element: " + l.getLast());

        System.out.println("Removed first element: " + l.removeFirst());
        System.out.println("Removed last element: " + l.removeLast());

        System.out.println("Final LinkedList: " + l);
	

	}
}	
