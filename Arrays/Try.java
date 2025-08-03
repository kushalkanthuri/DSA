public class Try {
    public static void trappedwatter(int prices[]){
        //cal lef max array
        int n=prices.length;
        int leftmax[]=new int[n];
        leftmax[0]=prices[0];
        for(int i=1;i<prices.length;i++){
            leftmax[i]=Math.max(prices[i], leftmax[i-1]);
        }
        int rightmax[]=new int[n];
        rightmax[0]=prices[n-1];
        for(int i=n-2;i>=0;i--){
            prices[i]=Math.max(prices[i],rightmax[i+1]);
        }
        int trappedwater=0;
        for(int i=0;i<n;i++){
            
            trappedwater+=Math.min(rightmax[i],leftmax[i]);

        }System.out.println(trappedwater);
        }
    public static void main(String[] args){
        int prices[]={0, 1, 0,  2, 1, 0, 1, 3, 2, 1, 2, 1};
        trappedwatter(prices);
    }
}