package String;
import java.util.Scanner;
public class removeconsecutive {

    public static void removeconsecutiveElements(String str){
        String result =  String.valueOf(str.charAt(0));
        for(int i=0;i<str.length();i++){
            char currentChar = str.charAt(i);
            char lastAdded = result.charAt(result.length() - 1);
             if (currentChar != lastAdded) {
                result += currentChar;
            }
           System.out.println(result);
           
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        removeconsecutiveElements(str);
    }
}
