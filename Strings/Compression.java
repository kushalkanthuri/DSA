package Strings;

public class Compression {
    public static String compress(String str){
        StringBulider sb =new StringBuilder("");
        for(int i=0;i<str.length() && str.charAt(i)==str.charAt(i+1)){
            Integer count=1;
            if()
        }
    }
    public static void main(String[] args) {
        String str="aaabbccccdddd";
       System.out.println(compress(str));
    }
    
}
