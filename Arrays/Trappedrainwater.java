public class Trappedrainwater {
    public static void trappedwater(int heights[]){
        int n=heights.length;
        //calucate left most boundary ->array
        int leftmax[]=new int[n];
        leftmax[0]=heights[0];
        for(int i=1;i<n;i++){
            leftmax[i]=Math.max(heights[i],leftmax[i-1]);//compares present height and previous height
        }
        //calucate right most boundary ->array
        int rightmax[]=new int[n];
        rightmax[n-1]=heights[n-1];
        for(int i=n-2;i>=0;i--){
            rightmax[i]=Math.max(heights[i],rightmax[i+1]);
        }
        //calucate trapped water
        int trappedwater=0;
        for(int i=0;i<n;i++){
            int waterlevel=Math.min(rightmax[i],leftmax[i]);
            trappedwater+=waterlevel-heights[i];
        }System.out.println(trappedwater);
    }
    public static void main(String[] args) {
        int heights[]={0,1,0,2,1,0,1,3,2,1,2,1};
        trappedwater(heights);
        
    }
    
}
