public class Printnums1ton {
    public static void printnums(int n){
        if(n==10){
            System.out.print(n+" ");
            return;
        }
        System.out.print(n+" ");
        printnums(n+1);
    }
    public static void main(String[] args) {
        int n=1;
        printnums(n);
    }
}
