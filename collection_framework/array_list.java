import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

class Demo {
    public static void main(String[] args) {
        
        List<Object> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");

        System.out.println("Initial list: " + list);

        
        list.add(1, "Mango");
        System.out.println("After adding 'Mango' at index 1: " + list);

        
        Collection<Object> moreFruits = Arrays.asList("Orange", "Grapes");
        list.addAll(2, moreFruits);
        System.out.println("After adding more fruits at index 2: " + list);

       
        list.set(0, "Pineapple");
        System.out.println("After setting index 0 to 'Pineapple': " + list);

        
        Object fruit = list.get(3);
        System.out.println("Element at index 3: " + fruit);

       
        Object removed = list.remove(2);
        System.out.println("Removed element at index 2: " + removed);
        System.out.println("After removal: " + list);

        
        int indexOfBanana = list.indexOf("Banana");
        System.out.println("First index of 'Banana': " + indexOfBanana);

        
        list.add("Banana"); 
        System.out.println("List after adding another 'Banana': " + list);
        int lastIndexOfBanana = list.lastIndexOf("Banana");
        System.out.println("Last index of 'Banana': " + lastIndexOfBanana);
    }
}
