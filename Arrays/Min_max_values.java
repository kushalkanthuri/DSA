public class Min_max_values {
    public static int Min_max_value(int num[]){
        int Largest=Integer.MIN_VALUE;//-infinity......to get max value
        int smallest=Integer.MAX_VALUE;//+infinity.....to get min value
        for(int i=0;i<num.length;i++){
            if(Largest<num[i]){
             Largest=num[i];//update the largest value
            }
            if(smallest>num[i]){
                smallest=num[i];//update
            }
        
        }
        System.out.println("smallest value:"+smallest);
        return Largest;
    }
    public static void main(String[] args) {
        int num[]={8,10,2,4,3,9,5,1,11};
        int result=Min_max_value(num);
        System.out.println("Largest value:"+result);

    }
    
}
