import java.util.*;
class Quicksort{
    public static void quicksort(int arr[],int si,int ei){
        if(si>=ei){
            return;
        }
        int pidx=partition(arr,si,ei);
        quicksort(arr, si, pidx-1);//left part
        quicksort(arr, pidx+1, ei);//right part
    }
    public static int partition(int arr[],int si,int ei){
        int pivot=arr[ei];
        int i=si-1;//iterator to make space
        for(int j=si;j<=ei;j++){
            if(arr[j]<pivot){
                i++;
                //swap
                int temp=arr[j];
                arr[j]=arr[i];
                arr[i]=temp;
            }
        }
        //to add pivot value in crct position
        i++;
        int temp=pivot;
        arr[ei]=arr[i];
        arr[i]=temp;
        return i;
    }
    public static void main(String[] args) {
        int arr[]={3,2,1,5,4};
        quicksort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}