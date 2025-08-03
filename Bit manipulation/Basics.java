public class Basics {
    //10=1010 we want 0 at index 2->Getting ith bit
    public static int GetIthbit(int n,int i){
        int bitamsk=1<<i;//to get ith position that we want to perform operations
        if((n & bitamsk)==0){
            return 0;
        }else{
            return 1;
        }
    }
    //10=1010 we want change 0 at i=2 to 1 ->Setting ith bit
    public static int SetIthbit(int n,int i){
        int bitamsk=1<<i;
        return n|bitamsk;
    }
    //10=1010 we want clear 1 at i=1 to 0 ->Clear ith bit 
    public static int ClearIthbit(int n,int i){
        int bitamsk=~(1<<i);
        return n & bitamsk;
    }
    //15 = 1111 we want clear last 2 0's 
    public static int ClearlastIthbits(int n,int i){
        int bitamsk=(-1)<<i;
        return n & bitamsk;
    }
    public static void main(String[] args) {
       System.out.println( ClearlastIthbits(15, 2));
    }
}
