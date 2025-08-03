public class Oddsandeven {
    public static void main(String[] args) {
        int a[][]={{10,2,3},
                    {4,5,6},
                    {7,8,9}};
        int even=0;
        int odd=0;
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[0].length;j++){
                if(a[i][j]%2==0){
                    even++;
                }else{
                    odd++;
                }
            }
        }System.out.println("Frequency of odd numbers:"+odd);
         System.out.println("Frequency of even numbers:"+even);
    }
    
}
