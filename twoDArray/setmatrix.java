package twoDArray;
import java.util.Scanner;
public class setmatrix {

  public static void setZeros(int arr[][]){
    int row = arr.length;
    int col =arr[0].length;

     
 
//identify which rows and columns are contain zeros
     for(int i=0;i<row;i++){
      for(int j=0;j<col;j++){
        if(arr[i][j] == 0){
          arr[i][0] =0;
          arr[0][j]=0;
        }
      }
       {
     
     }
     }

    

      for(int i=0;i<row;i++){
        for(int j=0;j<col;j++){
          System.out.print(arr[i][j]);
        }
        System.out.println();
      }
    
  }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int col = sc.nextInt();
        int arr[][] = new int [row][col];

        for(int i=0;i<row;i++){
          for(int j=0;j<col;j++){
            arr[i][j] = sc.nextInt();
          }
        }

        //print matrix
         for(int i=0;i<row;i++){
          for(int j=0;j<col;j++){
           System.out.print(arr[i][j]+ " ");
          }
          System.out.println();
        }

        setZeros(arr);
       

        
    }
}
