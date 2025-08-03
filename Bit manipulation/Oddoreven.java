

public class Oddoreven {
    public static void oddoreven(int n){
        int bitmask=1;
        if((n&bitmask)==0){
            //even number
            System.out.println("Even number");
        }else{
            //odd number
            System.out.println("Odd number");
        }
    }
    public static void main(String[] args) {
        int n=9;
        oddoreven(n);
    }
}
