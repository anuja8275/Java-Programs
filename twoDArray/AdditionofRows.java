package twoDArray;
import java.util.*;
public class AdditionofRows {

    public static int[][] takeInput(){
        Scanner sc = new Scanner(System.in);
        
        int row=sc.nextInt();
        int cols = sc.nextInt();
        int A[][] = new int[row][cols];

        for(int i=0;i<row;i++){
            for(int j=0;j<cols;j++){
                A[i][j] = sc.nextInt();
            }
        }
        return A;
    }

     
   
    public static void rowWiseSum(int[][] mat) {


		//Your code goes 
        int m = mat.length;
      
        if (mat.length == 0) {
            return;
        }else{
              int n = mat[0].length;
              for(int i=0;i<m;i++){
            int sum =0;
            for(int j=0;j<n;j++){
                 sum += mat[i][j];
            }
             System.out.print(sum + " ");
        }
        }
        
	}
    public static void main(String[] args) {
        int arr[][] =takeInput();
        rowWiseSum(arr);

    }
}
