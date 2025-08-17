import java.util.*;

class Demo
{
	public static void main(String args[])
	{
	
	Stack s = new Stack();

	System.out.println("Add aaa: " + s.add("aaa")); 
        System.out.println("Add bbb: " + s.add("bbb")); 
        System.out.println("Add ccc: " + s.add("ccc"));

	System.out.println("Push ddd onto stack: " + s.push("ddd"));
	System.out.println("Pop operation: removed top element -> "+s.pop());
	System.out.println("Peek operation: current top element -> " +s.peek());
	System.out.println("Search for 'bbb': Position from top = " +s.search("bbb"));
	System.out.println("Search for 'ddd': Position from top = " +s.search("ddd"));
	System.out.println("Search for 'eee': Position from top = " +s.search("eee"));

	}
}	
