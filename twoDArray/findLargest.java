package twoDArray;
import java.util.Scanner;
public class findLargest {

	public static  int[][] takeInput(){
		Scanner sc = new Scanner(System.in);
		int row =sc.nextInt();
		int col =sc.nextInt();
        int A[][] = new int[row][col];
		for(int i=0;i<row;i++){
			for(int j=0;j<col;j++){
					A[i][j] =sc.nextInt();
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

	public static void main(String [] args){
		int arr[][] = takeInput();
		printArray(arr);
		findLargest(arr);
	}

	public static void findLargest(int mat[][]){
		//Your code goes here
        int m=mat.length;
        int n=mat[0].length;
        int largestrow = Integer.MIN_VALUE;
        int largestCol = 0;
        int col =0;
        int row =0;
        //checking in row
        for(int i=0;i<m;i++){
            int sumrow=0;
            for(int j=0;j<n;j++){
                sumrow =sumrow+mat[i][j];
            }
            if(sumrow>largestrow){
                largestrow = sumrow;
                row =i;
            }
        }
        
      
        //checking in column
        for(int j=0;j<n;j++){
            int sumcol=0;
            for(int i=0;i<m;i++){
                sumcol =sumcol+mat[i][j];
            }
            if(sumcol>largestCol){
                largestCol = sumcol;
                col = j;
            }
        }
        
       
        if(largestCol >largestrow){
            System.out.println(largestCol);
            System.out.println("column");
              System.out.println(col);
        }else{
            System.out.println(largestrow);
             System.out.println("row");
              System.out.println(row);
        }

	}

}

