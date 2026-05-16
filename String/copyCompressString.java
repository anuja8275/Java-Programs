package String;
import java.util.Scanner;
public class copyCompressString {

    public static String getCompressedString(String str) {
		// Write your code here.
		
		String outPutString = "";
		 char lastConsicativeChar = ' ';
		for(int i=0;i<=str.length();i++){
            int count =1;
			char element =str.charAt(i);
            lastConsicativeChar = element;
			for(int j=i+1;j<str.length();j++){
				if(str.charAt(i) == str.charAt(j)){
					count =count +1;
					
				}else {
					break;
				}
			}
			 if(count > 1 && lastConsicativeChar != element){
                outPutString = outPutString + element + count;
                System.out.println(count);               
            }else if (lastConsicativeChar != element){
                outPutString = outPutString + element;
            }
		}
		
			return outPutString;
	}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
       System.out.println(getCompressedString(str)); 
    }
    
}

phqghumeaylnlfdxfircvscxggbwkfnqduxwfnfozvsrtkjprepggxrpnrvystmwcysyycqpevikeffmznimkkasvwsrenzkycxf
phqghumeaylnlfdxfircvscxg2bwkfnqduxwfnfozvsrtkjprepg2xrpnrvystmwcysy2cqpevikef2mznimk2asvwsrenzkycxf
phqghumeaylnlfdxfircvscxg2bwkfnqduxwfnfozvsrtkjprepg2xrpnrvystmwcysy2cqpevikef2mznimk2asvwsrenzkycx

