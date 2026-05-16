package String;
import java.util.Scanner;
public class palindromeString {
    public static boolean palindrome(String str){
        String reverse = "";
        for(int i=str.length()-1;i>=0;i--){
            reverse = reverse +str.charAt(i);  
        }
        if(str.equals(reverse)){
             return true;
        }
        return false;
       
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(palindrome(str));
       
    }
}


