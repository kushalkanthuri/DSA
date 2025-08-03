import java.util.*;
class Mergesort{
    public static void mergesort(int arr[],int si,int ei){
        if(si>=ei){
            return;
        }
        //kaam
        int mid=si+(ei-si)/2;
        //divide the array into sub arrays
        mergesort(arr, si, mid);//Left part
        mergesort(arr, mid+1, ei);//right part
        merge(arr,si,mid,ei);
    }
    public static void merge(int arr[],int si,int mid,int ei){
        int temp[]=new int[ei-si+1];
        int i=si;//Iterator of left part
        int j=mid+1;//Iterator of right part
        int k=0;//idx for temp
        while(i<=mid && j<=ei){
            if(arr[i]<arr[j]){
                temp[k]=arr[i];
                i++;
            }
            else{
                temp[k]=arr[j];
                j++;
            }
            k++;
        }
        //Left over left part array elements
        while(i<=mid){
            temp[k++]=arr[i++];
        }
        //right over left part array elements
        while(j<=ei){
            temp[k++]=arr[j++];
        }
        //copy all temp elements to original array
        for(k=0,i=si;k<temp.length;k++,i++){
            arr[i]=temp[k];
        }
    }
    public static void main(String[] args) {
        int arr[]={38,27,43,10};
        mergesort(arr,0,arr.length-1);
        System.out.print(Arrays.toString(arr));
    }
}