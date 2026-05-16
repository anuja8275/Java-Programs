package String;
import java.util.Scanner;
public class reversewholeString {

    public static void reverseString(String str){
        String reverse =" ";
        for(int i=str.length()-1;i>=0;i--){
            reverse = reverse +str.charAt(i);
        }
        System.out.print(reverse+" ");
    }    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String strArray [] = str.split(" ");
        for(int i=0;i<strArray.length;i++){
            reverseString(strArray[i]);
        }
    }
}
