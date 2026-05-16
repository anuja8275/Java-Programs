package twoDArray;
import java.util.Scanner;
/**
 * Problem statement
You are given a 2D array of integers ‘A’ of length ’N’x’M’, where ‘N’ is the number of rows and ‘M’ is the number of columns. Check if the given array forms a square matrix and returns its diagonal elements.

A Square matrix is one that has an equal number of rows and columns.

Example:
Input:
3 3
1 2 3
4 5 6 
7 8 9

Output: 
YES
1 5 9

Explanation:
The number of rows and columns is equal, so the given array forms a square matrix.
Detailed explanation ( Input/output format, Notes, Images )
Constraints :
1  <= T <= 10
1  <= N,M <= 50
1 <= A[i] <= 1000
Time Limit: 1 sec
Sample Input 1:
2
3 3
1 2 3
4 5 6
7 8 9
2 3
1 3 2 
4 5 5
Sample Output 1:
YES
1 5 9
NO
Explanation Of Sample Input 1 :
Test 1:
The number of rows and columns is equal, so the given array forms a square matrix.

Test 2:
The number of rows and columns is not equal, so the given array doesn’t form a square matrix.
Sample Input 2 :
2
2 2
1 2
2 1
1 1
3
Sample Output 2 :
YES
1 1
YES
3
 */
public class squarematrix {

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

     public static String sqrMat(int [][]mat, int n, int m,int diag[]) 
    {
        // Write your code here.
        String str="";
       
        if(n == m){
            str = "YES";
         
            for(int i=0;i<n;i++){
                diag[i] = mat[i][i];
            }
           
        }else{

           str = "NO";
          
        }
        
        return str;
    }
    
    public static void main(String[] args) {
        int arr[][] = takeInput();
        int n =arr.length;
        int m = arr[0].length;
        int dig [] = new int[n];
        sqrMat(arr, n, m, dig);
       
        
    }
}
