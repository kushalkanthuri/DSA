//print no.of 7's in 2d array
public class PrintFrequency {
    public static void main(String[] args) {
        int matrics[][]={{1,4,7},
                        {3,2,7}};
        int count=0;
        for(int i=0;i<matrics.length;i++){
            for(int j=0;j<matrics[0].length;j++){
                if(matrics[i][j]==7){
                    count++;
                }

         }
     }System.out.println("count of 7 in 2D array:"+count);

        
    }
   
}
