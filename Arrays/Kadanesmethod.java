// Online Java Compiler
// Use this editor to write, compile and run your Java code online

class Main {
    public static int minChar(String s) {
    // Write your code here
    StringBuilder sb=new StringBuilder(s);
    int l=0;
    int r=s.length()-1;
    int count=0;
    
    while(l<r){
        char ch1=sb.charAt(l);
     char ch2=sb.charAt(r);
        
        if(ch1==ch2){
            l++;
            r--;
        }
        else{
            sb.insert(l,sb.charAt(r));
            count++;
        }
    }
    return count;
    
}
public static void main(String[] args) {
    String s="abc";
    System.out.println(minChar(s));
}
}