import java.util.ArrayList;

public class listinterface {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        System.out.println("List: " + list);
        list.remove("Banana");
        System.out.println("After removing Banana: " + list);
        System.out.println("Element at index 1: " + list.get(1));
        System.out.println("Size of List: " + list.size());
    }
    
}
