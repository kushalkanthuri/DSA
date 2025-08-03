public class Practice {
    //largest number 
    public static int largestnumber(int num[]){
      int largest=Integer.MIN_VALUE;
      for(int i=0;i<num.length;i++){
         if(num[i]>largest){
            largest=num[i];
         }
      }return largest;
    }
    //reverse array
    public static void reverse(int num[]){
     int first=0;
     int last=num.length-1;
     while (first<=last) {
      int temp=num[last];
      num[last]=num[first];
      num[first]=temp;
      first++;
      last--;
     }
     //print reverse array
     for(int i=0;i<num.length;i++){
      System.out.print(num[i]+" ");
     }
    }
    //paris in array
    public static void pairs(int num[]){
      for(int i=0;i<num.length;i++){
         int cur=num[i];
         for(int j=i+1;j<num.length;j++){
            System.out.print("("+ cur+"," + num[j]+")");
         }System.out.println();
      }
    }
    //print subarrays
    public static void subarrays(int num[]){
      for(int i=0;i<num.length;i++){ 
         for(int j=i;j<num.length;j++){
            for(int k=i;k<=j;k++){
               System.out.print(num[k]+" ");
            }System.out.println();
         }System.out.println();
      }
    }
    //max subarray
   public static void bruteforce(int num[]){
      int maxsum=Integer.MIN_VALUE;
      for(int i=0;i<num.length;i++){
         for(int j=i;j<num.length;j++){
            int currsum=0;
            for(int k=i;k<=j;k++){
               currsum+=num[k];
            }
            if(maxsum<currsum){
               maxsum=currsum;
            }
         }
      }System.out.println("maxsum"+maxsum);
   }
   //kadanes 
   public static void kadanes(int num[]){
      int cs=0;
      int ms=Integer.MIN_VALUE;
      for(int i=0;i<num.length;i++){
         cs+=num[i];
         if(cs<0){
            cs=0;
         }
         ms=Math.max(ms, cs);
      }System.out.println(ms);
   }
    public static void main(String[] args) {
       int num[]={1,2,3,4,5}; 
       kadanes(num);
       }
    }

