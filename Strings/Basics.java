package Strings;

public class Basics {
    public static void PrintLetters(String name){
        for(int i=0;i<name.length();i++){
            System.out.print(name.charAt(i)+" ");
        }

    }
    public static void main(String[] args) {
        String name="kvsaikushal";
        PrintLetters(name);
    }
}
