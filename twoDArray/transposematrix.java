package twoDArray;

import java.util.Scanner;

/*

You are given a matrix ‘MAT’. Print and return the transpose of the matrix. The transpose of a matrix is obtained by changing rows to columns and columns to rows. In other words, transpose of a matrix A[][] is obtained by changing A[i][j] to A[j][i].

For example:
Let matrix be : 
1 2
3 4

Then transpose of the matrix will be: 
1 3
2 4
Detailed explanation ( Input/output format, Notes, Images )
Constraints :
1 <= T <= 10
1 <= M, N <= 3*10^3
0 <= MAT[i][j] <= 10^7

Time Limit: 1 sec
Sample Input 1 :
2
2 2
1 2
3 4
3 2
1 2 
2 3
3 4
Sample Output 1 :
1 3
2 4
1 2 3
2 3 4
Explanation For Sample Input 1 :
For test case 1: 
The transpose of the matrix will be: 
1 3
2 4

For test case 2:    
The transpose of the matrix will be: 
1 2 3
2 3 4
Sample Input 2 :
2
2 3
1 2 3 
3 4 5
2 1
1
2
Sample Output 2 :
1 3
2 4 
3 5
1 2
import java.util.* ;
import java.io.*; 
 
public class Solution {

	public static int[][] transpose(int m, int n, int[][] mat) {
		// Write your code here
	}

}


*/

public class transposematrix {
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
    public static void printArray(int Arr[][]){
		int m =Arr.length;
		int n = Arr[0].length;
		for(int i[]:Arr){
			for(int j:i){
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}
    public static int[][] transpose(int m, int n, int[][] mat) {
		// Write your code here
        int Tmatrix [][] = new int[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                Tmatrix[i][j] = mat[j][i];
            }
        }


        return Tmatrix;
	}
    public static void main(String[] args) {
        int arr [][] = takeInput();
        int m =arr.length;
        int n =arr[0].length;
        printArray(transpose(m,n,arr));
        
    }
}
