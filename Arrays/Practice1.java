public class Practice1 {
    //reverse array
    public static void reverse(int num[]){
       int first=0;
       int last=num.length-1;
       while(first<=last){
        int temp=num[last];
        num[last]=num[first];
        num[first]=temp;
        first++;
        last--;
       }
       //to print
       for(int i=0;i<num.length;i++){
        System.out.print(num[i]+" ");
    }
}
    //pairs in array
    public static void pairs(int num[]){
        for(int i=0;i<num.length;i++){
            for(int j=i+1;j<num.length;j++){
                System.out.print("("+ num[i] +","+num[j] +")");
            }System.out.println();
        }
    }
    //print sub array
    public static void subarray(int num[]){
      for(int i=0;i<num.length;i++){
        for(int j=i;j<num.length;j++){
        for(int k=i;k<=j;k++){
            System.out.print(num[k]+" ");
        }System.out.println();
        }System.out.println();
      }
    }
    //maxsubarray brute force
    public static void bruteforce(int num[]){
        
        int ms=Integer.MIN_VALUE;
        for(int i=0;i<num.length;i++){
            for(int j=i;j<num.length;j++){
                int sum=0;
                for(int k=i;k<=j;k++){
                    sum+=num[k];
                }
                ms=Math.max(sum, ms);
            }
        }System.out.println(ms);
    }
    //kadanes approach
    public static void kadanes(int num[]){
        int ms=Integer.MIN_VALUE;
        int cs=0;
        for(int i=0;i<num.length;i++){
            cs+=num[i];
            if(cs<0){
                cs=0;
            }
            ms=Math.max(cs, ms);
        }
        System.out.println(ms);
    }
    
    public static void main(String[] args) {
        int num[]={-1,-2,-3,-4};
       bruteforce(num);
       kadanes(num);
                
    }
}