package twoDArray;
import java.util.Scanner;
public class setzeros {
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

    public static void printArray(int Arr[][]) {
        for (int i[] : Arr) {
            for (int j : i) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void markzeros(int matrix[][],int row, int col){
        int n =matrix.length;
        int m =matrix[0].length;

        // For row
        for(int i=0;i<m;i++){
            if(matrix[row][i] != 0){
                matrix[row][i] = -1;
            }
        }

        // For col  
        for(int i=0;i<n;i++){
            if(matrix[i][col] != 0){
                matrix[i][col] = -1;
            }
        }

    }

     public static void setZeros(int matrix[][]) {
        int n =matrix.length;
        int m =matrix[0].length;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j] == 0){
                    markzeros(matrix, i, j);
                }
            }
        }

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j] ==-1){
                   matrix[i][j] = 0; 
                }
            }
        }
    }
      public static void main(String[] args){
       int Arr[][] = takeInput();
       setZeros(Arr);
        printArray(Arr);
    }
}



/*4
4 2

1 0
2 7
3 0
4 8*/


