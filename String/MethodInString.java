package String;

public class MethodInString {
    public static void main(String[] args) {
        //methods on string
        //length
        //charAt
        //uppercase lowercase
        //trim
        //substring
        //replace

        String str = "Hello Coding ninjas";
        System.out.println(str.length());
        System.out.println(str.charAt(1));
        System.out.println(str.toUpperCase());
        String str1 = "   this is               ";
        System.out.println(str1);
        String str2 = "coding is good";
        System.out.println(str2.substring(5));
        System.out.println(str2.substring(0, 5));
        System.out.println(str2.replace('o', '@'));
    }
}
