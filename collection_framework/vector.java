import java.util.*;

class Demo {
    public static void main(String args[]) {
	Vector v = new Vector();
	ArrayList al=new ArrayList();

	System.out.println(v.add("aaa")); 
        System.out.println(v.add("bbb")); 
        System.out.println(v.add("ccc"));

	System.out.println(v.add("ddd"));
	System.out.println(v.firstElement());
	System.out.println(v.lastElement());
	System.out.println(v.elementAt(2));
	//System.out.println(v.removeElementAt(0));
	//System.out.println(v.removeElement(0));
	//System.out.println(v.removeAllElements());

	v.removeElementAt(0);  
        System.out.println("After removing element at index 0: " + v);

        System.out.println(v.removeElement(0)); 

        v.removeAllElements();
        System.out.println("After removing all elements: " + v);

	}
}
	
	

