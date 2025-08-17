import java.util.*;

class Demo {
    public static void main(String args[]) {

        HashSet hs = new HashSet();

	System.out.println(hs.add("aaa"));
	System.out.println(hs.add("bbb")); 
        System.out.println(hs.add("ccc"));
	System.out.println(hs.add("aaa"));
	System.out.println(hs.add(null));
	System.out.println(hs.add(null));
	System.out.println("HashSet contents: " + hs);

	LinkedHashSet lhs = new LinkedHashSet();

        System.out.println(lhs.add("aaa")); 
        System.out.println(lhs.add("bbb"));  
        System.out.println(lhs.add("ccc"));  
        System.out.println(lhs.add("aaa"));  

        System.out.println("LinkedHashSet contents: " + lhs);

	}
}
