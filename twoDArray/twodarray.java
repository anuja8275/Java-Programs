package String.twoDArray;
import java.util.Scanner;


public class twodarray {
 public static void main(String[] args) {
      
    int arr[][]=new int[4][5];
    for(int i=0;i<4;i++)
    {
        for(int j=0;j<5;j++)
        arr[i][j]=i*j;
    }
    System.out.print(arr[3][4]);
}
    
    // public static static int[] printRowWise(int [][]a) {
    //     // Write your code here.
    //       int m=a.length;
    //       int n=a[0].length;
    //       int [] newArray = new int[m*n];
    //       int k=0;
    //       System.out.println(m);
    //       System.out.println(n);
           
    //       for(int i=0;i<m;i++){
    //         for(int j=0;j<n;j++){
    //                 newArray[k] = a[i][j];
    //                 k++;
    //         }
    //       }
    //       return newArray;
         
    //    }
       
    
}
