public class stringprogram {
    public static void main(String[] args) {
        String str = "Hello world!";
        System.out.println("Original String: " +str);
        int length = str.length();
        System.out.println("Length of the string: " +length);
        String upper = str.toUpperCase();
        System.out.println("Uppercase: " + upper);
        String lower = str.toLowerCase();
        System.out.println("Lowercase: " + lower);
        String substring = str.substring(0, 5);
        System.out.println("Substring: " +substring);
        boolean containsHello = str.contains("Hello");
        System.out.println("Contains 'Hello': " + containsHello);
    }
}
