import java.util.ArrayList;

public class arralistoperation {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        list.add("San");
        list.add("Rubs");
        list.add("Sheena");
        System.out.println("ArrayList: " + list);
        list.remove("Sheena");
        System.out.println("After removing Sheena: " +list);
        System.out.println("Element at index 1: " +list.get(1));
        System.out.println("Size of ArrayList: " + list.size());
    }
}
