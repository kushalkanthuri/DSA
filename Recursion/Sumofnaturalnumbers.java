public class Sumofnaturalnumbers {
    public static int Sum(int n){
        if(n==1){
            return 1;
        }
        int snm1=Sum(n-1);
        int sn=n+snm1;
        return sn;
      
    }
    public static void main(String[] args) {
        int n=2;
        System.out.println(Sum(n));
    }
}
