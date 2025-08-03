public class binarysearch {
    public static int binarysearch(int num[],int key){
        int start=0;
        int end=num.length-1;
        while(start<=end){
            int mid=(start+end)/2;
            if(key==num[mid]){
                return mid;
            }
            if(key>num[mid]){
                start=mid+1;
            }
            if(key<num[mid]){
                end=mid-1;
            }
        }return -1;
    }
    public static void main(String[] args) {
        int num[]={1,2,3,4,5,6,7,8,9,10};
        int key=101;
        System.out.println(binarysearch(num,key));
    }
}
