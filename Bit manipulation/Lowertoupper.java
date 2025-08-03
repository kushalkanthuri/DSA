public class Lowertoupper {
    public static void main(String[] args) {
        for(int ch='A';ch<='Z';ch++){
            //ch|00100000(' ') to get lower case
            System.out.print((char)(ch|' ')+" ");
        }
    }
}
