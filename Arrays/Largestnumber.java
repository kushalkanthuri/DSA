import java.util.Arrays;

public class Largestnumber {
    public static void main(String[] args) {
        int numbers[]={10,7,9,11,880,23,100,4};
        Arrays.sort(numbers);
        int result=numbers.length;
        System.out.println("Largest number :"+numbers[result-1]);
    }
    
}
