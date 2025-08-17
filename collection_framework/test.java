import java.util.*;

class Demo implements Comparable<Demo> {

    int a;
    int b;

    Demo(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public String toString() {
        return this.a + " " + this.b;
    }

    public int compareTo(Demo d) {
        return new Integer(this.a).compareTo(d.a);  // Sort by 'a'
    }
}

class Test {
    public static void main(String args[]) {
        Demo d1 = new Demo(10, 20);
        Demo d2 = new Demo(30, 40);

        TreeSet<Demo> ts = new TreeSet<>();  // Generics fix

        ts.add(d2);
        ts.add(d1);

        for (Demo d : ts) {  // Now types match
            System.out.println(d);
        }
    }
}
