//sum of 2nd row in 2D array
public class Sumofrow {
    public static void main(String[] args) {
        int matrics[][]={{1,2,3},
                        {11,4,3},
                        {7,8,9}};
        int sum=0;
      
    //calucate 2d row sum(1st approach)
    //  for(int i=1;i<matrics.length-1;i++){
    //     for(int j=0;j<matrics[0].length;j++){
    //         sum+=matrics[i][j];
    //     }
    //  }System.out.println(sum);
    // }
    //2nd appraoch
    for(int j=0;j<matrics[0].length;j++){
        sum+=matrics[1][j];
    }System.out.println("sum of 2nd Row :"+sum);
        }
    }