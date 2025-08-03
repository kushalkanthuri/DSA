class Linearsearch {
    public static int Linear_search(int numbers[],int target){
        //travesing of array->go through of all elements
        for(int i=0;i<numbers.length;i++){
            //con for linear search
            if(numbers[i]==target){
                return i;//return index value to main fun
            }
    }
    return -1;//if element not found in array return -1
}
    public static void main(String[] args) {
        int numbers[]={10,2,4,9,3,6,8,1,5,7};
        int target=7;
        int result=Linear_search(numbers,target);
        if(result==-1){ 
              System.out.println("Element not found:");
        }else{
            System.out.println("Index of target valus is:"+result);
        }
  
        }
    }
