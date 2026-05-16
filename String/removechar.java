package String;
import java.util.Scanner;
public class removechar {
    
    public static void main(String [] args){
		Scanner sc = new Scanner(System.in);
		String str =sc.nextLine();
		char ch1 = sc.next().charAt(0);
		String resultvalue =removeAllOccurrencesOfChar(str, ch1);
        System.out.println(resultvalue);
	}
	public static String removeAllOccurrencesOfChar(String str, char ch) {
		// Your code goes here
        String result="";
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!=ch){
                result = result +str.charAt(i);
            }
        }

        return result;
	}
}
