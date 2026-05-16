package String;
import java.util.Scanner;
public class palindromewithanothermethod {

    public static boolean ispalindrome(String str){
         int left=0;
         int right=str.length() -1;
         while(left<right){
            if(str.charAt(left) == str.charAt(right)){
                return true;
            }
            left++;
            right--;

         }

       return false;
    }

    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        String str = sc.nextLine();
        System.out.println(ispalindrome(str));  
    }
}
