package String;

import java.util.Scanner;
public class reverseCharString {

    public static String reverseString(char[] arr){
        String reverse = "";
        for(int i=arr.length-1;i>=0;i--){
                reverse =reverse +arr[i];
        }
        System.out.println(reverse);
        return reverse;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        char ch [] =str.toCharArray();

        reverseString(ch);
    }
}
