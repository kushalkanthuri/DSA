public class Binary_search {
    public static int Binarysearch(int num[],int key){
        int start=0;
        int end=num.length-1;
       //comparisions
        while(start<=end){
            int mid=start+(end-start)/2;//we get mid index
            if(num[mid]==key){
                return mid;
            }
            if(num[mid]>key){//take 1st half
                end=mid-1;
            }
            else{//take 2nd half
                start=mid+1;
            }
        }return -1;

    }
  
    public static void main(String[] args){
        int num[]={2,3,5,7,8,9,11,14,15,16};
        int key=16;
        System.out.println("Index of key value:"+Binarysearch(num,key));
    }
    
}
