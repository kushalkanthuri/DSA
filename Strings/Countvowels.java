package Strings;

public class Countvowels {
    public static String countvowels(String name){
        Integer count=0;
        for(int i=0;i<name.length();i++){
            if(name.charAt(i)=='a'||name.charAt(i)=='i'||name.charAt(i)=='o'||name.charAt(i)=='u'||name.charAt(i)=='e'){
                count++;
            }
        }return count.toString();
    }
    public static void main(String[] args) {
        String name="Kushaleio iiii";
        System.out.println(countvowels(name));
    }
}
