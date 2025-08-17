import java.util.*;

class Demo {
    public static void main(String args[]) {

        StringBuffer sb1 = new StringBuffer("Rasika");
        StringBuffer sb2 = new StringBuffer("Shraddha");
        StringBuffer sb3 = new StringBuffer("Shlok");
        StringBuffer sb4 = new StringBuffer("Mansi");
        StringBuffer sb5 = new StringBuffer("Anjali");

        TreeSet<StringBuffer> ts = new TreeSet<>(new MyComparator());
        ts.add(sb1);
        ts.add(sb2);
        ts.add(sb3);
        ts.add(sb4);
        ts.add(sb5);

        System.out.println(ts);
    }
}

class MyComparator implements Comparator<StringBuffer> {
    public int compare(StringBuffer sb1, StringBuffer sb2) {
        int len1 = sb1.length();
        int len2 = sb2.length();

        if (len1 < len2) {
            return -1;
        } else if (len1 > len2) {
            return 1;
        } else {
            return sb1.toString().compareTo(sb2.toString());
        }
    }
}
