package String;
import java.util.Scanner;
public class highestoccur {

    
    public static void highestoccurFrequency(String str){
        char charArray[] =str.toCharArray();
        String alreadyVisited = "";
        int max = 0;
        char result = charArray[0]; 
        //abbabc
        for(int i=0;i<charArray.length;i++){
            char ch =charArray[i];
            if(alreadyVisited.contains(String.valueOf(ch))){
                int count =0;
                
                alreadyVisited = alreadyVisited + ch;
                for(int j=0;j<charArray.length;j++){
                    if(charArray[j] == ch){
                        count++;
                    
                    }
                }
            
                if(count >max){
                    max =count;
                    result =ch;
                }
            }
        }
            
        }
       
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        highestoccurFrequency(str);
    }
}
