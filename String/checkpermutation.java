package String;
import java.util.Scanner;
public class checkpermutation {

    public static boolean checkpermutationvalue(String str1,String str2){
        boolean ispermutation;  

        char[] str1Arr = str1.toCharArray();
        char[] str2Arr = str2.toCharArray();
        String alreadyVerified = "";

        // Check if lenght equal
        if(str1Arr.length != str2Arr.length){
            return false;
        }
        
        // Iterate over both arrays for lenght - 1 
        for(int i=0; i< str1Arr.length -1; i++){
           // From first array find frequency of i char
            char ch1 = str1Arr[i];

            if(!alreadyVerified.contains(String.valueOf(ch1))){

                int ch1Freq = 0;

                for(int j=0; j< str1Arr.length; j++){
                    if(str1Arr[j] == ch1){
                        ch1Freq ++;
                    } 
                }

                int ch2Freq = 0;
            // Find freqy
                for(int j=0; j< str2Arr.length; j++){
                        if(str2Arr[j] == ch1){
                        ch2Freq ++;
                    }
                }

                System.out.println(ch1 + " - " + ch1Freq + " - " + ch2Freq);
                
                if(ch1Freq != ch2Freq){
                    return false;
                }else{
                    alreadyVerified = alreadyVerified + ch1;
                }
            }
            
            
        }
        
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1=sc.nextLine();
        String str2 = sc.nextLine();
        System.out.println(checkpermutationvalue(str1,str2));
    }
}
