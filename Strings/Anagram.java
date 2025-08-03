// You are using GCC
import java.util.*;
class Main
{
    private static boolean checkSum(int[] sumleft,int k)
    {
        boolean r=true;
        for(int i=0;i<k;i++){
            if(sumleft[i]!=0){
                r=false;
            }
        }
        return r;
    }
    private static boolean subsetSum(int[] S,int n,int[] sumleft,int[] A,int k){
        if(checkSum(sumleft,k)){
            return true;
        }
        if(n<0){
            return false;
        }
        boolean result =false;
        for(int i=0;i<k;i++){
            if(!result && (sumleft[i]-S[n])>=0){
                A[n]=i+1;
                sumleft[i]=sumleft[i]-S[n];
                result=subsetSum(S,n-1,sumleft,A,k);
                sumleft[i]=sumleft[i]+S[n];
            } 
        }return result;
    }
       
        public static void partition(int[] S,int k){
            int n=S.length;
            if(n<k){
                System.out.println("k-partition of set S is not possible");
                return;
            }
            int[] sumleft=new int[k];
            Arrays.fill(sumleft,sum/k);
            boolean result=(sum%k)==0 &&subsetSum(S,n-1,sumleft,A,K);
            if(!result){
                System.out.println("k-partition of set S is not possible ");
                return;
            }
            for(int i=0;i<k;i++){
                System.out.println("partition"+i+"is");
                for(int j=0;j<n;j++){
                    if(A[j]==i+1){
                        System.out.println(S[j]+"");
                    }
                }System.out.println();
            }
        }
        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            int S[]=new int[n];
            for(int i=0;i<n;i++){
                S[i]=sc.nextInt();
                int k=sc.nextInt();
                partition(S,k);
            }
        
    }
}