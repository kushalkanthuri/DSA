public class Bubblesort {
    public static void bubble_sort(int num[]){
        for(int i=0;i<num.length-1;i++){//iteration of each element
            for(int j=0;j<num.length-1-i;j++){//num.length-1-i ->last iteration avasaram ledh bcz already sorted.
                if(num[j]>num[j+1]){
                    //swap
                    int temp=num[j];
                    num[j]=num[j+1];
                    num[j+1]=temp;
                }
            }
            
        }
    }
    public static void main(String[] args) {
        int num[]={2,1,3};//unsorted array
        bubble_sort(num);
        for(int i=0;i<num.length;i++){//to print array
            System.out.print(num[i]+" ");
         }
        
    }
    
}
