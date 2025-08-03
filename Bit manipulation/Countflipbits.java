public class Countflipbits {
    public static int flipbits(int start,int end){
        int count=0;
        while(start>0 || end>0){
            int lsb1=(start & 1) ;//start ka lsb
            int lsb2=(end & 1) ;//end ka lsb
            if(lsb1 !=lsb2){
                count++;
            }
            start =start>>1;//shift by1
            end =end>>1;
        }return count;
    }
    public static void main(String[] args) {
        int start=0b10100;//by default it take integer as dec to convert dec to bin us 0b before
        int end= 0b11001;
        System.out.println(flipbits(start,end));
        
        
    }
}
