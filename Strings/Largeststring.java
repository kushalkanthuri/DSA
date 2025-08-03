/*
largest string->we say str is largest according to his lexical order(check aplhabet by aplhabet)
for ex:-"apple", "mango"......mango is largest bcz m is larger than a
*/
package Strings;
public class Largeststring {
    public static void main(String[] args) {
        String fruits[]={"apple","kevi","grapes"};
        String largest=fruits[0];
        for(int i=1;i<fruits.length;i++){
            //for lexical order comparision
            if(largest.compareTo(fruits[i])<0){//<0 means smaller so update
                largest=fruits[i];
            }
        }System.out.println(largest);
    }
    
}
