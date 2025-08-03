//lower triangler matric
//1.matric must be square matrics(rows and colums must be equal)
public class Lowertriangular {
    public static void main(String[] args) {
        int a[][]={{1,2,3},
                {4,5,6},
                {7,8,9}};
        int r1=a.length;
        int c1=a[0].length;
        if(r1!=c1){
            System.out.println("matric should be square matric");
        }else{
            for(int i=0;i<a.length;i++){
                for(int j=0;j<a[0].length;j++){
                    if(j>i){//condition
                        System.out.print(0+" ");}
                        else{
                            System.out.print(a[i][j]+" ");
                        }
                }System.out.println();
            }
        }
    }
    
}
