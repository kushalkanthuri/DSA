public class Selectionsort {
    public static void selectionsort(int num[]){
        for(int i=0;i<num.length-1;i++){
            int minpos=num[i];
            for(int j=i+1;j<num.length-1;j++){
                if(num[minpos]>num[j]){
                    minpos=j;
                }
            }//swap
            
            int temp=num[minpos];
            num[minpos]=num[i];
            num[i]=temp;
        }
        }
        public static void printnum(int num[]){
            //print array elements
            for(int i=0;i<num.length;i++){
                System.out.print(num[i]+" ");
            }
    }
    public static void main(String[] args) {
        int num[]={5,4,1,3,2};
        selectionsort(num);
        printnum(num);
    }
    
}
