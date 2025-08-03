public class Firstoccurence {
    public static int frstoccur(int num[],int key,int i){
        if(i==num.length-1){
            return -1;
        }
        if(num[i]==key){
            return i;
        }
        return frstoccur(num, key, i+1);
    }
    public static void main(String[] args) {
        int num[]={2,3,5,4,5,6,7,8,9,8,9};
        System.out.println(frstoccur(num,90,0));
    }
}
