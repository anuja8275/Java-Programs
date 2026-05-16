package twoDArray;
import java.util.Scanner;
public class maxColum {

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

    public static void largestCol (int Arr[][]){
      
        int m =Arr.length;
        int n = Arr[0].length;
        int largest =Integer.MIN_VALUE;
        int columnIdx=Integer.MIN_VALUE;
        
        for(int j=0;j<m;j++){
             int sum=0;
            for(int i=0;i<n;i++){
                sum = sum +Arr[i][j];
            }
        if(sum>largest){
            largest =sum;
            columnIdx=j;
        }
        }
        System.out.println(largest);
         System.out.println(columnIdx);

    }



    public static void main(String[] args) {
        int Arr[][] = takeInput();
        printArray(Arr);
        largestCol(Arr);

    }
}
