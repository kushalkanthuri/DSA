public class Diagonalsum {
    public static void brute_force(int matrics[][]){//O(n^2)
        int sum=0;
        for(int i=0;i<matrics.length;i++){
            for(int j=0;j<matrics[0].length;j++){
                //primary diagonal sum condition
                if(i==j){
                    sum+=matrics[i][j];
                }
                //secondary diagonal sum condition
                else if(i+j==matrics.length-1){
                    sum+=matrics[i][j];
                }
            }
        }System.out.println("Sum of diagonals:"+ sum);
    }
    public static void optimised_approach(int matrics[][]){//O(n)
        int sum=0;
        for(int i=0;i<matrics.length;i++){
            //primary diagonal
            sum+=matrics[i][i];
            //2nd diagonal
            if(i!=matrics.length-i-1){
                sum+=matrics[i][matrics.length-i-1];
            }
        }System.out.println(sum);
    }
    public static void main(String[] args) {
        int matrics[][]={{1,2,3,4},
                       {5,6,7,8},
                       {9,10,11,12},
                       {13,14,15,16}};
                       brute_force(matrics);
                       optimised_approach(matrics);
    }
    
}
