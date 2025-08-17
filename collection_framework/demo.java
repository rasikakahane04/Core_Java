import java.util.HashSet;
class Demo {
    public static void main(String args[]) {
        HashSet al = new HashSet();
        System.out.println(al.add("aaa")); 
        System.out.println(al.add("bbb")); 
        System.out.println(al.add("ccc"));
        System.out.println(al.add("aaa")); 
        System.out.println(al); // Output set elements
    }
}
