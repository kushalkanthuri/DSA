public class Searchinsortedmatrix {
    public static boolean brute_force(int matrics[][],int key){
        for(int i=0;i<matrics.length;i++){
            for(int j=0;j<matrics[0].length;j++){
                if(matrics[i][j]==key){
                    System.out.println("Key is found at index"+"("+i+","+j+")");
                   return true;
                }
                }
            }System.out.println("Key is not found ");
            return false;
        }
    
    public static boolean staircase_approach(int matrics[][],int key){
        int row=matrics.length-1;
        int cl=0;
        while(row>=0 && cl<matrics[0].length){
            if(matrics[row][cl]==key){
                System.out.println("key is found at index"+"("+row+","+cl+")");
                return true;
            }
            else if(key<matrics[row][cl]){ 
                row--;//Go up
            }else{
                cl++;//Go right
            }
        }System.out.println("Key is not found");
        return false;
       
    }
    public static void main(String[] args) {
        int matrics[][]={{1,2,3,4},
                       {5,6,7,8},
                       {9,10,11,12},
                       {13,14,15,16}};
        int key=13;
        //brute_force(matrics, key);
        staircase_approach(matrics,key);
        
    }
    
}
