public class Prefixsummethod {
    public static void prefixsum(int num[]){
        int currsum=0;
        int maxsum=Integer.MIN_VALUE;//- infinty
        //create a prefix array
        int prefix[]=new int[num.length];
        prefix[0]=num[0];//by default so no need calucations
        //calucate prefix array
        for(int i=1;i<prefix.length;i++){
            //prefix sum=previous term+curr sum
            prefix[i]=prefix[i-1]+num[i];
        }
        for(int i=0;i<num.length;i++){
            int start=i;
            for(int j=i;j<num.length;j++){
                int end=j;
                //formula to calucate curr sum
                currsum=start==0 ? prefix[end] : prefix[end]-prefix[start-1];
                if (maxsum<currsum){
                    maxsum=currsum;
                }
            }
        }System.out.println("maxsubarray sum:"+maxsum);
    }
      public static void main(String[] args) {
        int num[]={1,2,3,4,5};
        prefixsum(num);
      }
    
}