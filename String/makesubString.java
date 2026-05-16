package String;
import java.util.Scanner;
public class makesubString {
    

    public static void possibleSubString(String str){
         String substring =" ";
        for(int i=0;i<str.length();i++){
           for(int j=i;j<str.length();j++){
               substring = str.substring(i,j+1);
                System.out.println(substring);
           }

        }
       
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
       
        possibleSubString(str);
    }
}
