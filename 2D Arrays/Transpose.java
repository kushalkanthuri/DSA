//Transpose -->rows=colums and colums=rows
public class Transpose {
    public static void main(String[] args) {
        int a[][]={{1,2,3},
                    {4,5,6},
                     {7,8,9}};
        
        int t[][]=new int[a.length][a[0].length];//transpose matrix
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[0].length;j++){
                t[i][j]=a[j][i];
            }
        }//print Transpose matrix
        for(int i=0;i<t.length;i++){
            for(int j=0;j<t[0].length;j++){
                System.out.print(t[i][j]+" ");
             }System.out.println();
        }
    }
}
