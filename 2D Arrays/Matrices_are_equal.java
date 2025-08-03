class Matrices_are_equal{
    public static void main(String[] args) {
        int a[][]={{1,2,3},
                    {4,5,6},
                    {7,8,9}};
        int b[][]={{1,2,3},
                     {4,5,6},
                    {7,8,9}};
        boolean flag=true;
        int r1=a.length;
        int c1=a[0].length;
        int r2=b.length;
        int c2=b[0].length;
        if(r1!=r2 || c1!=c2){
            flag=false;
        }
        else{
            for(int i=0;i<r1;i++){
                for(int j=0;j<c1;j++){
                    if(a[i][j]!=b[i][j]){
                        flag=false;
                        break;
                    }
                }
            }
        }if(flag){
            System.out.println("matrics are equal");
        }else{
            System.out.println("matrics are not equal");
        }
       
            }
        }
    
