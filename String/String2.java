package String;

public class String2 {
    public static void main(String[] args) {
        String str = new String("Welcome");

        // passing char array

        char ch[] = {'c','o','d','i','n','g'};
        String str1 = new String(ch);
        System.out.println(str1);

        //passing byte array

        char ch1[] = {97,98,99,100,101};
        String str2 = new String(ch1);
         System.out.println(str2);
    }
}
