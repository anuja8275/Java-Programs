package String;
import java.util.Scanner;
public class CountSplit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        countWords(str);
    }

    public static void countWords(String str){
       
        String s[] =str.split(" ");
        System.out.print(s.length);
        
    }
}
