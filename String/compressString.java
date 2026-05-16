package String;
import java.util.Scanner;
public class compressString {

    public static void getCompressedString(String str){
        
        int count = 1;
        String outPut = new String();
       char lastConsicativeChar = ' ';
         
        for(int i=0;i<str.length()-1;i++){
             char element =str.charAt(i);
             count = 1;
              
             
            for(int j=i+1;j<str.length()-1;j++){
                if(str.charAt(i) == str.charAt(j)){
                    count = count+1;
                }else
                    break;
            }
            if(count > 1 && lastConsicativeChar != element){
                outPut = outPut + element + count;
                lastConsicativeChar = element;                
            }else if (lastConsicativeChar != element){
                outPut = outPut + element;
            }
        }
        System.out.println(outPut);
    }
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);
        String str =sc.nextLine();
        getCompressedString(str);
    }
}
