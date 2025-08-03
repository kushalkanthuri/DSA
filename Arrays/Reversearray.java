class Reversearray{
    //by using temp variable
    public static void reverse_array(int num[]){
        int first=0;
        int last=num.length-1;
        while(first<=last){
            int temp=num[last];//temp==last
            num[last]=num[first];//last==frst
            num[first]=temp;//frst=temp(last)
            first++;
            last--;

        }
         
    }
    public static void main(String[] args ){
        int num[]={2,4,6,8,10};
        reverse_array(num);
        //print reverse array
        for(int i=0;i<num.length;i++){
            System.out.print(num[i]+" ");
        }

    }
}