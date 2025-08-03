public class Matrixoperations {
    //add 2 matrics
    public static void addition(int mat1[][],int mat2[][]){
        int mat3[][]=new int[mat1.length][mat1[0].length];
        for(int i=0;i<mat1.length;i++){
            for(int j=0;j<mat1[0].length;j++){
                 mat3[i][j]=mat1[i][j]+mat2[i][j];//add
                 System.out.print(mat3[i][j]+" ");
            }System.out.println();
        }
    }
    public static void subtraction(int mat1[][],int mat2[][]){
        int mat3[][]=new int[mat1.length][mat1[0].length];
        for(int i=0;i<mat1.length;i++){
            for(int j=0;j<mat1[0].length;j++){
                 mat3[i][j]=mat1[i][j]-mat2[i][j];//sub
                 System.out.print(mat3[i][j]+" ");
            }System.out.println();
        }
    }
    public static void main(String[] args) {
        int mat1[][]={{1,2,3},
                    {4,5,6},
                    {7,8,9}};
        int mat2[][]={{10,11,12},
                    {13,14,15},
                    {16,17,18}};
        addition(mat1,mat2);
        subtraction(mat1, mat2);
        
    }
    
}
