package String;
import java.util.Scanner;
public class revewhole {

    public static void reverseCharString(String str){
        String result = "";
        String arrayString [] = str.split(" ");
         for(int i=0;i<arrayString.length;i++){
           result = result + getRev(arrayString[i]);
           if(i < arrayString.length-1){
             result = result + " ";
           }
         }

         System.out.println("OutPut --> " + result);
    }

    public static String getRev(String str){
        String rev = "";
        char[] strArr = str.toCharArray();
        for(int i=strArr.length-1; i>=0; i--){
            rev = rev + strArr[i];
        }
        return rev;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        reverseCharString(str);
    }
}
