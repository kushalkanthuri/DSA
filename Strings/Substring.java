package Strings;
public class Substring {
    public static void printsubstring(String name,int si,int ei){
        String substr="";
            for(int i=si;i<ei;i++){
                substr+=name.charAt(i);
            }
            System.out.println(substr);
    }
    public static void main(String[] args) {
        String name="kushal kanthuri";
        printsubstring(name, 0, 15);

    }
    
}
