public class Practice {
    public static void bubblesort(int num[]){
        for(int i=0;i<num.length;i++){
            for(int j=0;j<num.length-1-i;j++){
                if(num[j]>num[j+1]){
                    //swap
                    int temp=num[j];
                    num[j]=num[j+1];
                    num[j+1]=temp;
                }
            }
        }
        for(int i=0;i<num.length;i++){
            System.out.print(num[i]+" ");
        }
    }
    public static void selectionsort(int num[]){
        for(int i=0;i<num.length;i++){
            int minpos=num[i];
            for(int j=i+1;j<num.length-1;j++){
                if(num[minpos]>num[j]){
                    minpos=j;
                }
          }
           //swap
        int temp=num[minpos];
        num[minpos]=num[i];
        num[i]=temp;
            
        }
        for(int i=0;i<num.length;i++){
            System.out.print(num[i]+" ");
        }
       
    }
    public static void main(String[] args) {
        int num[]={5,4,1,3,2};
       
        selectionsort(num);

    }
}
