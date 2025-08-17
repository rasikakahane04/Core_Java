import java.util.*;

class Demo {
    public static void main(String args[]) {
        ArrayList al = new ArrayList();

        al.add("aaa"); 
        al.add("bbb"); 
        al.add("ccc");
        al.add("ddd");
        al.add("eee");

        System.out.println("Original List: " + al);

        ListIterator litr = al.listIterator();
        int a = 0;

        System.out.println("\n=== Forward Traversal + add(), nextIndex(), previousIndex() ===");
        while (litr.hasNext()) {
            System.out.println("Next Element: " + litr.next());
            System.out.println("Next Index: " + litr.nextIndex());
            System.out.println("Previous Index: " + litr.previousIndex());
            litr.add(a += 100);  // add() method
        }

        System.out.println("\n=== Backward Traversal + set(), remove() ===");
        while (litr.hasPrevious()) {
            Object element = litr.previous();
            System.out.println("Previous Element: " + element);

   
            if ("ccc".equals(element)) {
                litr.set("CCChanged"); 

         
            if (element instanceof Integer) {
                litr.remove();
            }
        }

        System.out.println("\nFinal List: " + al);
    }
}
}