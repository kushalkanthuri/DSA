public class Practice {
    public static void pattern(int n){
        for(int i=0;i<n;i++){
            int count=i+1;
            for(int j=0;j<n;j++){
                if(count>5){
                    count=1;
                    System.out.print(count+" ");
                    count++;
                }else{
                    System.out.print(count+" ");
                    count++;
                }
            }System.out.println();
        }
    }
    public static int Evenorodd(int n){
        int bitmask=1;
        if((n & bitmask)==0){
            return 0;
        }return 1;
    }
    public static int GetIthbit(int n,int i){
        int bitmask=1<<i;
        if((n&bitmask)==0){
            return 0;
        }return 1;
    }
    public static int SetIthbit(int n,int i){
        int bitmask=1<<i;
        return n|bitmask;
    }
    public static void main(String[] args) {
        //System.out.println(Evenorodd(9));
        //System.out.println(GetIthbit(10, 1));
        //System.out.println(SetIthbit(10, 3));
        //int x=6;
       // System.out.println(x+"+"+1+"is"+-~x);
       pattern(5);
    }
}
