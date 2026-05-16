package String;

public class MethodsinString2 {
    //indexof
    //lastinexof
    //compareTo
    //equals
    public static void main(String[] args) {
        String str = "Heloo world";
        String str2 = "Heloo";
        System.out.println(str.indexOf('o'));
        System.out.println(str.lastIndexOf('o'));
        System.out.println(str2.compareTo(str));
        System.out.println(str.equals(str2));
    }
}
