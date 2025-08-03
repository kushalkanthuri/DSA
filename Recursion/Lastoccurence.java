public class Lastoccurence {
    public static int lastoccur(int num[],int key,int i){
        if(i==0){
            return -1;
        }
        if(num[i]==key){
            return i;
        }
        return lastoccur(num, key, i-1);
    }
    public static void main(String[] args) {
        int num[]={2,2,2,2,2};
        System.out.println(lastoccur(num,2,num.length-1));
    }
}
