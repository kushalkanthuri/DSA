public class Containduplicate {
    public static boolean repeated(int num[]){
        for(int i=0;i<num.length;i++){
            for(int j=i+1;j<num.length;j++){
                if(num[i]==num[j]){
                    return true;
                }       
            }
        }return false;
    }
    public static void main(String[] args){
        int num[]={1, 1, 3, 3, 4, 3, 2, 4, 2};
        System.out.println(repeated(num));

    }
    
}
