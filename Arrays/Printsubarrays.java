class Printsubarrays{
    public static void subarrays(int num[]){
        int Ts=0;//total subarrays
        for(int i=0;i<num.length;i++){//iteration of each element 2,4,6,8,10
            for(int j=i;j<num.length;j++){

                for(int k=i;k<=j;k++){//printing sub arrays
                    System.out.print(num[k]+" ");

                }Ts++;
                System.out.println();
            } System.out.println();
          }  
          System.out.println(Ts);
    }
    public static void main(String[] args){
        int num[]={2,4,6,8,10};//array creation
        subarrays(num);
    }
}