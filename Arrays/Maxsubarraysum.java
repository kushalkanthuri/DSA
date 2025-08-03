class Maxsubarraysum{
    public static void printmaxsum(int num[]){
        int currsum=0;
        int maxsum=Integer.MIN_VALUE;//-infinity
        for(int i=0;i<num.length;i++){//iteration of each element
            int start=i;//starting index
            for(int j=i;j<num.length;j++){
                int end=j;//ending index
                currsum=0;
                for(int k=start;k<=end;k++){
                    currsum+=num[k];//adding sub arrays 
                }System.out.println(currsum);//printing sum of each subarrays
            }if(maxsum<currsum){
                maxsum=currsum;
            }
        }System.out.println("Max subarray sum:"+maxsum);
    }
    public static void main(String[] args) {
        int num[]={1,-2,3,4,5};//array creation
        printmaxsum(num);
    }
}