public class Spiralmatrix {
    public static void spiral(int [][]matrics){
        int startrow=0;
        int endrow=matrics.length-1;
        int startcl=0;
        int endcl=matrics[0].length-1;
        while(startrow<=endrow && startcl<=endcl){
            //top
            for(int j=startcl;j<=endcl;j++){
               System.out.print(matrics[startrow][j]+" ");
            }
            //right
            for(int i=startrow+1;i<=endrow;i++){
                System.out.print(matrics[i][endcl]+" ");
            }
            //bottom
            for(int j=endcl-1;j>=startcl;j--){
                //condition to work on any type of matric
                if(startrow==endrow){
                    break;
                }
                System.out.print(matrics[endrow][j]+" ");
            }
            //left
            for(int i=endrow-1;i>=startrow+1;i--){
                 //condition to work on any type of matric
                if(startcl==endrow){
                    break;
                }
                
                System.out.print(matrics[i][startcl]+" ");
            }
            startrow++;
            startcl++;
            endrow--;
            endcl--;
        }

    }
    public static void main(String[] args) {
        int matrics[][]={{1,2,3,4},
                       {5,6,7,8},
                       {9,10,11,12},
                       {13,14,15,16}};
        spiral(matrics);
                    
                        
    }
    
}
