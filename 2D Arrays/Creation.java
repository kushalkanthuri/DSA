import java.util.Scanner;

public class Creation {
    //to search a element
        public static boolean search(int matrix[][],int key){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[0].length;j++){
               if(matrix[i][j]==key){
                System.out.println("key is found at index"+"("+i+","+j+")"); 
                return true;
               }
            }       
         }System.out.println("Key not found");
         return false;

    }
    public static void main(String[] args) {
        //create 2D array
        int matrix[][]=new int [3][3];//3X3 matrix
        int n=matrix.length;//total lenght
        int m=matrix[0].length;//frst row length ==no.of columns
        Scanner sc=new Scanner(System.in);
        //input
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                matrix[i][j]=sc.nextInt();
            }
        }
        //to print
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(matrix[i][j]+" ");
            }System.out.println();
        }sc.close();
        int key=6;
        search(matrix,key);
    }
}
