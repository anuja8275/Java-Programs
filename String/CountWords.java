package String;
import java.util.Scanner;
public class CountWords {

    public static void countWords(String str){
        int count =0;
        for(int i=0;i<str.length();i++){

            if(str.charAt(i) == ' '){
                count++;
            }
        }
        System.out.println(count+1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        countWords(str);
    }
}
