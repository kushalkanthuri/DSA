public class Bounces {
    public static void main(String[] args) {
        double n=10.0;
        int m=3;
        double sum=n;
        for(int i=0;i<m;i++){
            double add=n*0.6;
            n=add;
            sum+=add;
        }
        
        System.out.println(sum);
    }
}
