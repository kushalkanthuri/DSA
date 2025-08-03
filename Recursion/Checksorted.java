public class Checksorted {
    public static boolean issorted(int num[],int i){
        if(i==num.length-1){
            return true;
        }
        if(num[i]>num[i+1]){
            return false;
        }
        return issorted(num, i+1);
    }
    public static void main(String[] args) {
        int num[]={1,2,30,4,5};
        int i=0;
        System.out.println(issorted(num,i));
    }
}
