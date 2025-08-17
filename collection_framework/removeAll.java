import java.util.ArrayList;
import java.util.HashSet;

class Demo {
    public static void main(String args[]) {
	ArrayList al=new ArrayList();
	HashSet hs=new HashSet();

	System.out.println(al.add("aaa")); 
        System.out.println(al.add("bbb")); 
        System.out.println(al.add("ccc"));

	System.out.println(hs.add("aaa"));
	System.out.println(hs.add("bbb")); 
        System.out.println(hs.add("ccc"));

	System.out.println(al.removeAll(al));
	System.out.println(al.contains("ccc"));
	System.out.println(al.containsAll(hs));
	System.out.println(al.retainAll(hs));
	System.out.println(al.size());
	System.out.println(al.isEmpty());
	System.out.println(hs.toArray());

	Object[] arr=al.toArray();
	for(Object o :arr)
	{
		System.out.println(o);
	}
	}
}
	