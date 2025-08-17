import java.util.ArrayList;
import java.util.HashSet;
class Demo {
    public static void main(String args[]) {
	ArrayList al=new ArrayList();
	System.out.println(al.add("aaa")); 
        System.out.println(al.add("bbb")); 
        System.out.println(al.add("ccc"));
	HashSet hs=new HashSet();
	System.out.println(hs.add("aaa"));
	System.out.println(hs.add("bbb")); 
        //System.out.println(hs.add("ccc"));
	System.out.println(hs.addAll(al));
	}
}